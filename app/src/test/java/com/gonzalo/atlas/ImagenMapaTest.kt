package com.gonzalo.atlas

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint
import android.os.Looper
import androidx.test.core.app.ApplicationProvider
import com.gonzalo.atlas.editor.Editor
import com.gonzalo.atlas.lienzo.ImagenMapa
import com.gonzalo.atlas.lienzo.Lienzo
import com.gonzalo.atlas.motor.Biblioteca
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.nio.file.Files

/**
 * Una imagen como el propio mapa (un mapa hecho en otro programa): entra a su tamaño en una capa debajo de todas, píxel a píxel, y lo que
 * se pinta después queda encima. Al reabrir el mapa, sigue ahí.
 */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [34], application = android.app.Application::class)
class ImagenMapaTest {
    private val ctx = ApplicationProvider.getApplicationContext<android.app.Application>()

    private fun espera(lz: Lienzo) {
        repeat(3) { val l = java.util.concurrent.CountDownLatch(1); lz.enHilo { l.countDown() }; l.await(); shadowOf(Looper.getMainLooper()).idle() }
    }

    /** Una imagen de cuatro cuadrantes (rojo, verde / azul, amarillo), en PNG. */
    private fun imagen(w: Int, h: Int): ByteArray {
        val b = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888); val c = Canvas(b); val p = Paint()
        p.color = 0xFFFF0000.toInt(); c.drawRect(0f, 0f, w / 2f, h / 2f, p)
        p.color = 0xFF00FF00.toInt(); c.drawRect(w / 2f, 0f, w.toFloat(), h / 2f, p)
        p.color = 0xFF0000FF.toInt(); c.drawRect(0f, h / 2f, w / 2f, h.toFloat(), p)
        p.color = 0xFFFFFF00.toInt(); c.drawRect(w / 2f, h / 2f, w.toFloat(), h.toFloat(), p)
        return ByteArrayOutputStream().also { b.compress(Bitmap.CompressFormat.PNG, 100, it) }.toByteArray()
    }

    private fun color(lz: Lienzo, capa: String, x: Int, y: Int): Int? =
        lz.capa(capa)!!.teselas[Lienzo.clave(Math.floorDiv(x, 256), Math.floorDiv(y, 256))]?.getPixel(Math.floorMod(x, 256), Math.floorMod(y, 256))

    @Test fun lasMedidasYElLienzoQueLaContiene() {
        val m = ImagenMapa.medidas { ByteArrayInputStream(imagen(600, 400)) }!!
        assertEquals(600, m.ancho); assertEquals(400, m.alto); assertEquals(1, m.muestra); assertFalse(m.reducida)
        assertEquals("el lienzo, en teselas enteras", 768, m.anchoMapa); assertEquals(512, m.altoMapa)
        // Una imagen más grande que el lienzo «Enorme» entra a la mitad las veces que haga falta
        assertEquals(1, ImagenMapa.muestraPara(8192, 6144)); assertEquals(2, ImagenMapa.muestraPara(16384, 12288)); assertEquals(4, ImagenMapa.muestraPara(20000, 500))
        assertNull("lo que no es una imagen", ImagenMapa.medidas { ByteArrayInputStream("hola".toByteArray()) })
    }

    @Test fun unMapaNuevoDesdeUnaImagen() {
        val png = imagen(600, 400)
        val med = ImagenMapa.medidas { ByteArrayInputStream(png) }!!
        val bib = Biblioteca(Files.createTempDirectory("atlas").toFile())
        val m = bib.creaMapa(bib.creaMundo("Prueba").id, "Importado", med.anchoMapa, med.altoMapa)
        val ed = Editor(m, ctx.resources); val lz = ed.lienzo; espera(lz)
        val antes = lz.capas.map { it.info.id }; val activa = lz.activa
        var bien: Boolean? = null
        ed.imagenComoMapa({ ByteArrayInputStream(png) }) { bien = it }
        espera(lz)
        assertEquals(true, bien)
        // Debajo de todas, y se sigue dibujando en la capa de antes
        assertEquals(antes.size + 1, lz.capas.size); assertEquals(antes, lz.capas.drop(1).map { it.info.id }); assertEquals(activa, lz.activa)
        val id = lz.capas.first().info.id
        assertEquals("Mapa", lz.capas.first().info.nombre)
        // Centrada en el lienzo (768×512): empieza en (84, 56), a su tamaño, con sus colores tal cual
        assertNull("fuera de la imagen no hay nada", color(lz, id, 40, 30)?.takeIf { it != 0 })
        assertEquals(0xFFFF0000.toInt(), color(lz, id, 84 + 10, 56 + 10))
        assertEquals(0xFF00FF00.toInt(), color(lz, id, 84 + 590, 56 + 10))
        assertEquals(0xFF0000FF.toInt(), color(lz, id, 84 + 10, 56 + 390))
        assertEquals(0xFFFFFF00.toInt(), color(lz, id, 84 + 590, 56 + 390))
        assertEquals("el borde entre cuadrantes, en su sitio", 0xFFFF0000.toInt(), color(lz, id, 84 + 299, 56 + 199))
        assertEquals(0xFFFFFF00.toInt(), color(lz, id, 84 + 300, 56 + 200))
        // Se guarda y, al reabrir, sigue siendo el mapa
        var guardado = false
        val l = java.util.concurrent.CountDownLatch(1); lz.enHilo { guardado = lz.guarda(); l.countDown() }; l.await()
        assertTrue(guardado)
        val lz2 = Lienzo(bib.abre(m.id)!!, ctx.resources).also { it.carga() }
        assertEquals(id, lz2.capas.first().info.id)
        assertEquals(0xFF00FF00.toInt(), color(lz2, id, 84 + 590, 56 + 10))
        // Y se puede deshacer
        ed.deshacer(); espera(lz)
        assertEquals(antes, lz.capas.map { it.info.id })
    }

    @Test fun enUnMapaMasPequenoEntraEnteraSinAgrandarse() {
        val png = imagen(1000, 500)
        val bib = Biblioteca(Files.createTempDirectory("atlas").toFile())
        val m = bib.creaMapa(bib.creaMundo("Prueba").id, "Pequeño", 512, 512)
        val ed = Editor(m, ctx.resources); val lz = ed.lienzo; espera(lz)
        var bien: Boolean? = null
        ed.imagenComoMapa({ ByteArrayInputStream(png) }) { bien = it }; espera(lz)
        assertEquals(true, bien)
        val id = lz.capas.first().info.id
        // 1000×500 en 512×512: a 512×256, centrada (de y = 128 a 384)
        assertNull(color(lz, id, 256, 100)?.takeIf { it != 0 })
        assertEquals(0xFFFF0000.toInt(), color(lz, id, 100, 150)); assertEquals(0xFFFFFF00.toInt(), color(lz, id, 400, 350))
        assertNotNull(color(lz, id, 5, 130)); assertNull(color(lz, id, 256, 400)?.takeIf { it != 0 })
        // Lo que no es una imagen: no se añade nada y se dice
        val capas = lz.capas.size
        var mal: Boolean? = null
        ed.imagenComoMapa({ ByteArrayInputStream("nada".toByteArray()) }) { mal = it }; espera(lz)
        assertEquals(false, mal); assertEquals(capas, lz.capas.size)
    }

    /**
     * Una imagen grande entra por franjas (sin estar nunca entera en memoria): tiene que quedar igual que de una vez. Aquí las franjas se
     * cortan de la imagen abierta (el decodificador por zonas de Android no existe de verdad en estas pruebas: da franjas en blanco), con
     * la misma forma en que él las da: un mapa de bits por franja, de usar y tirar.
     */
    @Test fun porFranjasQuedaIgual() {
        val png = imagen(700, 900)
        val med = ImagenMapa.medidas { ByteArrayInputStream(png) }!!
        val entera = android.graphics.BitmapFactory.decodeStream(ByteArrayInputStream(png))
        val bib = Biblioteca(Files.createTempDirectory("atlas").toFile())
        fun lienzo(): Lienzo { val ed = Editor(bib.creaMapa(bib.creaMundo("Prueba").id, "Grande", med.anchoMapa, med.altoMapa), ctx.resources); espera(ed.lienzo); return ed.lienzo }
        val r = android.graphics.RectF(34f, 62f, 734f, 962f)   // centrada en el lienzo de 768×1024
        val pedidas = ArrayList<Pair<Int, Int>>()
        val deUnaVez = lienzo(); val porFranjas = lienzo()
        var bien = false
        val l = java.util.concurrent.CountDownLatch(2)
        deUnaVez.enHilo { deUnaVez.ponImagenDeFondo("Mapa", r, 900, 1, { a, b -> ImagenMapa.Franja(entera, android.graphics.Rect(0, a, 700, b), false) }); l.countDown() }
        porFranjas.enHilo {
            bien = porFranjas.ponImagenDeFondo("Mapa", r, 900, 1, { a, b -> pedidas += a to b; Bitmap.createBitmap(entera, 0, a, 700, b - a).let { ImagenMapa.Franja(it, android.graphics.Rect(0, 0, it.width, it.height), true) } })
            l.countDown()
        }
        l.await(); espera(deUnaVez); espera(porFranjas)
        assertTrue(bien)
        assertEquals("una franja por fila de teselas", 4, pedidas.size)
        assertTrue("cada una, solo sus filas (y un par de más)", pedidas.all { (a, b) -> a >= 0 && b <= 900 && b - a <= 256 + 4 })
        val a = deUnaVez.capas.first().info.id; val b = porFranjas.capas.first().info.id
        assertEquals(deUnaVez.capa(a)!!.teselas.keys, porFranjas.capa(b)!!.teselas.keys)
        for (x in listOf(34, 40, 383, 384, 385, 700, 733)) for (y in listOf(62, 70, 255, 256, 257, 511, 512, 513, 767, 768, 769, 950, 961))
            assertEquals("($x, $y)", color(deUnaVez, a, x, y), color(porFranjas, b, x, y))
        assertEquals(0xFFFFFF00.toInt(), color(porFranjas, b, 700, 950)); assertEquals(0xFFFF0000.toInt(), color(porFranjas, b, 40, 70))
        // Si una franja no se puede leer, no se añade nada a medias
        val otro = lienzo(); val capas = otro.capas.size
        var mal = true
        val l2 = java.util.concurrent.CountDownLatch(1)
        otro.enHilo { mal = otro.ponImagenDeFondo("Mapa", r, 900, 1, { a2, _ -> if (a2 > 300) null else ImagenMapa.Franja(entera, android.graphics.Rect(0, 0, 700, 300), false) }); l2.countDown() }
        l2.await(); espera(otro)
        assertFalse(mal); assertEquals(capas, otro.capas.size)
    }
}
