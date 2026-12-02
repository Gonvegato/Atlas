package com.gonzalo.atlas.lienzo

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.BitmapRegionDecoder
import android.graphics.Rect
import java.io.InputStream

/**
 * Una imagen entera como el propio mapa: un mapa hecho en otro programa y exportado (PNG, JPG, WebP), para pintar encima las
 * fronteras, las rutas y los nombres. Entra a su tamaño (hasta [LADO_MAX] px de lado; más grande, a la mitad las veces que haga
 * falta) y, si es grande, por franjas: la imagen entera no llega a estar nunca en memoria además de sus teselas.
 */
object ImagenMapa {
    /** El lado mayor con el que entra una imagen (el del lienzo «Enorme»). */
    const val LADO_MAX = 8192
    /** Hasta aquí (bytes ya descomprimidos) se abre de una vez; por encima, por franjas. (Las pruebas lo bajan para probar las franjas.) */
    @Volatile internal var enteraHasta = 72L shl 20

    /** Lo que mide el archivo y cada cuántos píxeles se coge uno ([muestra]: 1 = todos, 2, 4…). */
    class Medidas(val ancho: Int, val alto: Int, val muestra: Int) {
        /** Lo que mide ya dentro del mapa. */
        val anchoUtil = maxOf(1, ancho / muestra)
        val altoUtil = maxOf(1, alto / muestra)
        /** El lienzo que la contiene (los lienzos van en múltiplos de una tesela). */
        val anchoMapa = techo(anchoUtil)
        val altoMapa = techo(altoUtil)
        val reducida get() = muestra > 1
    }

    /** Un trozo de la imagen: [zona] de [bmp] son las filas pedidas. [suelta]: es de usar y tirar. */
    class Franja(val bmp: Bitmap, val zona: Rect, val suelta: Boolean)

    fun techo(n: Int) = (n + Lienzo.L - 1) / Lienzo.L * Lienzo.L

    /** La muestra con la que una imagen de ese tamaño cabe en [LADO_MAX]. */
    fun muestraPara(ancho: Int, alto: Int, ladoMax: Int = LADO_MAX): Int { var n = 1; while (maxOf(ancho, alto) / n > ladoMax) n *= 2; return n }

    /** Lo que mide la imagen (sin abrirla entera); null si no es una imagen que se pueda leer. */
    fun medidas(abre: () -> InputStream?): Medidas? = runCatching {
        val o = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        abre()?.use { BitmapFactory.decodeStream(it, null, o) }
        if (o.outWidth <= 0 || o.outHeight <= 0) null else Medidas(o.outWidth, o.outHeight, muestraPara(o.outWidth, o.outHeight))
    }.getOrNull()

    /**
     * Abre la imagen y deja pedirle franjas: `franja(a, b)` da las filas [a, b) del archivo (a y b, múltiplos de la muestra salvo el
     * final), ya reducidas. Null si no se puede leer (o no cabe).
     */
    fun <T> conFranjas(abre: () -> InputStream?, m: Medidas, usar: (franja: (Int, Int) -> Franja?) -> T): T {
        val n = m.muestra
        val opciones = { BitmapFactory.Options().apply { inSampleSize = n; inPreferredConfig = Bitmap.Config.ARGB_8888 } }
        if (m.anchoUtil.toLong() * m.altoUtil * 4 <= enteraHasta) {
            val entera = runCatching { abre()?.use { BitmapFactory.decodeStream(it, null, opciones()) } }.getOrNull()
            try {
                return usar { a, b -> entera?.let { e -> Franja(e, Rect(0, minOf(e.height - 1, a / n), e.width, minOf(e.height, (b + n - 1) / n)), false) } }
            } finally { entera?.recycle() }
        }
        val flujo = runCatching { abre() }.getOrNull()
        @Suppress("DEPRECATION")
        val dec = runCatching { flujo?.let { BitmapRegionDecoder.newInstance(it, false) } }.getOrNull()
        try {
            return usar { a, b ->
                runCatching { dec?.decodeRegion(Rect(0, a, m.ancho, minOf(m.alto, b)), opciones()) }.getOrNull()?.let { Franja(it, Rect(0, 0, it.width, it.height), true) }
            }
        } finally { runCatching { dec?.recycle() }; runCatching { flujo?.close() } }
    }
}
