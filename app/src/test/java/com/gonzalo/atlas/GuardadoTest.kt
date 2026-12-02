package com.gonzalo.atlas

import android.graphics.Bitmap
import android.graphics.Canvas
import android.os.Looper
import androidx.test.core.app.ApplicationProvider
import com.gonzalo.atlas.editor.Editor
import com.gonzalo.atlas.lienzo.CapaPx
import com.gonzalo.atlas.lienzo.Lienzo
import com.gonzalo.atlas.motor.Biblioteca
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import java.io.File
import java.nio.file.Files

/**
 * Lo borrado se queda borrado al volver a abrir el mapa: vaciar una capa (o deshacer un cambio de capas) quita también del disco las
 * teselas que la capa tenía. Antes sus archivos se quedaban en la carpeta y, al reabrir, la capa vaciada volvía llena.
 */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [34], application = android.app.Application::class)
class GuardadoTest {
    private val ctx = ApplicationProvider.getApplicationContext<android.app.Application>()

    private fun espera(lz: Lienzo) {
        val l = java.util.concurrent.CountDownLatch(1); lz.enHilo { l.countDown() }; l.await()
        shadowOf(Looper.getMainLooper()).idle()
    }
    private fun enHilo(lz: Lienzo, f: () -> Unit) { val l = java.util.concurrent.CountDownLatch(1); lz.enHilo { f(); l.countDown() }; l.await() }

    private fun pinta(c: CapaPx, tx: Int, color: Int) {
        val t = Bitmap.createBitmap(256, 256, Bitmap.Config.ARGB_8888); Canvas(t).drawColor(color)
        c.teselas[Lienzo.clave(tx, 0)] = t; c.sucias += Lienzo.clave(tx, 0)
    }

    @Test fun vaciarUnaCapaYaGuardadaNoVuelveAlReabrir() {
        val bib = Biblioteca(Files.createTempDirectory("atlas").toFile())
        val m = bib.creaMapa(bib.creaMundo("Prueba").id, "Uno", 1024, 768)
        val ed = Editor(m, ctx.resources); val lz = ed.lienzo; espera(lz)
        val c = lz.capas.first { !it.info.referencia }
        enHilo(lz) { pinta(c, 0, 0xFFFF0000.toInt()); pinta(c, 1, 0xFF00FF00.toInt()); pinta(c, 2, 0xFF0000FF.toInt()) }
        var bien = false
        enHilo(lz) { bien = lz.guarda() }
        assertTrue("se guarda entero", bien)
        val carpeta = File(m.dir, "capas/${c.info.id}")
        assertEquals(3, carpeta.listFiles { f -> f.name.endsWith(".png") }!!.size)
        // Vaciar (lo que hace Capas → ⋯ → Vaciar) y guardar
        lz.cambiaCapas("Vaciar") { lz.capa(c.info.id)!!.teselas.clear() }; espera(lz)
        enHilo(lz) { lz.guarda() }
        assertEquals("en el disco ya no queda ninguna", 0, carpeta.listFiles { f -> f.name.endsWith(".png") }.orEmpty().size)
        // Al volver a abrir, sigue vacía
        val lz2 = Lienzo(bib.abre(m.id)!!, ctx.resources).also { it.carga() }
        assertTrue(lz2.capa(c.info.id)!!.teselas.isEmpty())
        // Deshacer la devuelve (y al guardar vuelven sus archivos); rehacer, la vacía otra vez también en el disco
        lz.deshacer(); espera(lz); enHilo(lz) { lz.guarda() }
        assertEquals(3, carpeta.listFiles { f -> f.name.endsWith(".png") }!!.size)
        lz.rehacer(); espera(lz); enHilo(lz) { lz.guarda() }
        assertEquals(0, carpeta.listFiles { f -> f.name.endsWith(".png") }.orEmpty().size)
    }

    @Test fun quitarUnaParteDeLaCapaSoloBorraEsaParteDelDisco() {
        val bib = Biblioteca(Files.createTempDirectory("atlas").toFile())
        val m = bib.creaMapa(bib.creaMundo("Prueba").id, "Uno", 1024, 768)
        val ed = Editor(m, ctx.resources); val lz = ed.lienzo; espera(lz)
        val c = lz.capas.first { !it.info.referencia }
        enHilo(lz) { pinta(c, 0, 0xFFFF0000.toInt()); pinta(c, 1, 0xFF00FF00.toInt()); lz.guarda() }
        // (como al cortar una selección a otra capa: una tesela entera deja de estar en la de origen)
        lz.cambiaCapas("Cortar") { lz.capa(c.info.id)!!.teselas.remove(Lienzo.clave(1, 0)) }; espera(lz)
        enHilo(lz) { lz.guarda() }
        val lz2 = Lienzo(bib.abre(m.id)!!, ctx.resources).also { it.carga() }
        assertEquals(setOf(Lienzo.clave(0, 0)), lz2.capa(c.info.id)!!.teselas.keys.toSet())
    }
}
