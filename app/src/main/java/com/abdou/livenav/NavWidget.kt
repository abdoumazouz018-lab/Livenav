package com.abdou.livenav

import android.content.Context
import android.graphics.Bitmap
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.ColorFilter
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.Image
import androidx.glance.ImageProvider
import androidx.glance.LocalSize
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.SizeMode
import androidx.glance.appwidget.appWidgetBackground
import androidx.glance.appwidget.cornerRadius
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.layout.ContentScale
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.layout.size
import androidx.glance.layout.width
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider

private val COMPACT = DpSize(130.dp, 130.dp)
private val WIDE = DpSize(250.dp, 110.dp)

// بيانات تجريبية في المرحلة 1 (تصبح حقيقية في المرحلة 4)
private const val DEST = "Central Park"
private const val ADDRESS = "Central Park · Cloverdale Lane"
private const val ETA = "~ 12 min"

class NavWidget : GlanceAppWidget() {

    override val sizeMode = SizeMode.Responsive(setOf(COMPACT, WIDE))

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        val theme = Themes.byName(Prefs.getTheme(context))
        val compactMap = MapRenderer.render(400, 400, theme, wide = false)
        val wideMap = MapRenderer.render(800, 352, theme, wide = true)
        provideContent { Content(theme, compactMap, wideMap) }
    }
}

@Composable
private fun Content(theme: NavTheme, compactMap: Bitmap, wideMap: Bitmap) {
    val isWide = LocalSize.current.width >= WIDE.width
    if (isWide) WideLayout(theme, wideMap) else CompactLayout(theme, compactMap)
}

@Composable
private fun CompactLayout(theme: NavTheme, map: Bitmap) {
    Box(
        modifier = GlanceModifier.fillMaxSize().appWidgetBackground()
            .cornerRadius(28.dp).background(ColorProvider(theme.mapBg))
    ) {
        Image(
            provider = ImageProvider(map), contentDescription = null,
            modifier = GlanceModifier.fillMaxSize(), contentScale = ContentScale.Crop
        )
        Column(modifier = GlanceModifier.fillMaxSize(), verticalAlignment = Alignment.Bottom) {
            Column(
                modifier = GlanceModifier.fillMaxWidth().height(72.dp)
                    .background(ColorProvider(theme.panel)).cornerRadius(28.dp)
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(modifier = GlanceModifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        DEST, maxLines = 1, modifier = GlanceModifier.defaultWeight(),
                        style = TextStyle(color = ColorProvider(theme.title), fontSize = 15.sp, fontWeight = FontWeight.Bold)
                    )
                    Chip(theme)
                }
                Spacer(GlanceModifier.height(3.dp))
                Text(
                    ADDRESS, maxLines = 1,
                    style = TextStyle(color = ColorProvider(theme.subtitle), fontSize = 10.sp)
                )
            }
        }
    }
}

@Composable
private fun WideLayout(theme: NavTheme, map: Bitmap) {
    Box(
        modifier = GlanceModifier.fillMaxSize().appWidgetBackground()
            .cornerRadius(28.dp).background(ColorProvider(theme.mapBg))
    ) {
        Image(
            provider = ImageProvider(map), contentDescription = null,
            modifier = GlanceModifier.fillMaxSize(), contentScale = ContentScale.Crop
        )
        Row(
            modifier = GlanceModifier.fillMaxSize().padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.Bottom
        ) {
            Column(modifier = GlanceModifier.defaultWeight()) {
                Text(
                    DEST, maxLines = 1,
                    style = TextStyle(color = ColorProvider(theme.title), fontSize = 17.sp, fontWeight = FontWeight.Bold)
                )
                Text(
                    ADDRESS, maxLines = 1,
                    style = TextStyle(color = ColorProvider(theme.subtitle), fontSize = 10.sp)
                )
            }
            Chip(theme)
        }
    }
}

@Composable
private fun Chip(theme: NavTheme) {
    Row(
        modifier = GlanceModifier.background(ColorProvider(theme.chip)).cornerRadius(16.dp)
            .padding(horizontal = 9.dp, vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            provider = ImageProvider(R.drawable.ic_walk), contentDescription = null,
            modifier = GlanceModifier.size(12.dp),
            colorFilter = ColorFilter.tint(ColorProvider(Color.White))
        )
        Spacer(GlanceModifier.width(3.dp))
        Text(
            ETA, maxLines = 1,
            style = TextStyle(color = ColorProvider(Color.White), fontSize = 10.sp, fontWeight = FontWeight.Bold)
        )
    }
}
