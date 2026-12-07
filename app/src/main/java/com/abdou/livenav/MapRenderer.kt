package com.abdou.livenav

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Path
import android.graphics.Shader
import androidx.compose.ui.graphics.toArgb

/**
 * يرسم الخريطة المصغرة كصورة (لأن الودجت لا يعرض خريطة حية).
 * المرحلة 1: مشهد تجريبي ثابت مطابق للتصميم. لاحقاً نمرّر له المسار الحقيقي.
 */
object MapRenderer {

    fun render(w: Int, h: Int, t: NavTheme, wide: Boolean): Bitmap {
        val bmp = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
        val c = Canvas(bmp)
        val u = minOf(w, h).toFloat()
        val ys = if (wide) 0.8f else 1f
        fun px(x: Float) = x * w
        fun py(y: Float) = y * ys * h

        c.drawColor(t.mapBg.toArgb())
        val p = Paint(Paint.ANTI_ALIAS_FLAG)

        // الحدائق
        p.style = Paint.Style.FILL
        p.color = t.park.toArgb()
        val park = Path().apply {
            moveTo(px(0f), py(0.25f)); lineTo(px(0.18f), py(0.22f)); lineTo(px(0.30f), py(0.32f))
            lineTo(px(0.28f), py(0.58f)); lineTo(px(0.08f), py(0.62f)); lineTo(px(0f), py(0.55f)); close()
        }
        c.drawPath(park, p)
        c.drawRect(px(0.62f), 0f, px(0.88f), py(0.19f), p)

        // النهر
        p.style = Paint.Style.STROKE
        p.strokeCap = Paint.Cap.BUTT
        p.strokeJoin = Paint.Join.ROUND
        p.strokeWidth = u * 0.085f
        p.color = t.river.toArgb()
        val river = Path().apply {
            moveTo(px(0.50f), 0f); lineTo(px(0.46f), py(0.20f)); lineTo(px(0.51f), py(0.40f))
            lineTo(px(0.46f), py(0.60f)); lineTo(px(0.51f), py(0.80f)); lineTo(px(0.47f), h.toFloat())
        }
        c.drawPath(river, p)

        // الطرق
        p.strokeWidth = u * 0.007f
        p.color = t.road.toArgb()
        for (x in listOf(0.10f, 0.28f, 0.62f, 0.76f, 0.90f)) c.drawLine(px(x), 0f, px(x), h.toFloat(), p)
        for (y in listOf(0.12f, 0.34f, 0.66f, 0.84f)) c.drawLine(0f, py(y), w.toFloat(), py(y), p)
        c.drawLine(px(0f), py(0.45f), px(0.25f), py(0.08f), p)
        c.drawLine(px(0.62f), py(0.95f), px(0.95f), py(0.60f), p)

        // المسار
        p.strokeWidth = u * 0.022f
        p.strokeCap = Paint.Cap.ROUND
        p.color = t.route.toArgb()
        val sx = px(0.26f); val sy = py(0.50f)
        val ex = px(0.74f); val ey = py(0.19f)
        val route = Path().apply {
            moveTo(sx, sy); lineTo(px(0.52f), py(0.495f))
            lineTo(px(0.50f), py(0.19f)); lineTo(ex, ey)
        }
        c.drawPath(route, p)

        // تدرج خلف النص في الحجم العريض
        if (wide) {
            p.reset(); p.isAntiAlias = true
            p.shader = LinearGradient(
                0f, h * 0.35f, 0f, h.toFloat(),
                t.scrim.copy(alpha = 0f).toArgb(), t.scrim.toArgb(), Shader.TileMode.CLAMP
            )
            c.drawRect(0f, h * 0.35f, w.toFloat(), h.toFloat(), p)
            p.reset(); p.isAntiAlias = true
        }

        // مؤشر الموقع الحالي + سهم الاتجاه
        val r = u * 0.07f
        p.style = Paint.Style.FILL
        p.color = t.marker.toArgb()
        c.drawCircle(sx, sy, r, p)
        c.save()
        c.rotate(45f, sx, sy)
        p.color = 0xFFFFFFFF.toInt()
        val arrow = Path().apply {
            moveTo(sx, sy - r * 0.55f); lineTo(sx + r * 0.45f, sy + r * 0.45f)
            lineTo(sx, sy + r * 0.15f); lineTo(sx - r * 0.45f, sy + r * 0.45f); close()
        }
        c.drawPath(arrow, p)
        c.restore()

        // دبوس الوجهة
        val pr = u * 0.08f
        p.color = 0xFFFFFFFF.toInt()
        c.drawCircle(ex, ey, pr, p)
        p.color = 0xFFE5484D.toInt()
        c.drawCircle(ex, ey - pr * 0.15f, pr * 0.38f, p)
        val tip = Path().apply {
            moveTo(ex - pr * 0.3f, ey + pr * 0.05f); lineTo(ex + pr * 0.3f, ey + pr * 0.05f)
            lineTo(ex, ey + pr * 0.5f); close()
        }
        c.drawPath(tip, p)
        p.color = 0xFFFFFFFF.toInt()
        c.drawCircle(ex, ey - pr * 0.15f, pr * 0.14f, p)

        return bmp
    }
}
