package com.v2ray.ang.ui.mobile.compose.glass

import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp

/**
 * A painted glass disc, for controls that sit *inside* the layer the dock records for its glass.
 *
 * Those controls cannot sample the backdrop: drawing the backdrop needs the control, and drawing the
 * control needs the backdrop, so HWUI recurses in `RenderNode::prepareTreeImpl` until the native
 * stack overflows. This modifier paints the glass look directly instead — a translucent body, a
 * top-lit gradient and a bright rim — which costs nothing and cannot recurse.
 *
 * [isDark] comes from the caller because this is not a composable and so cannot read the theme.
 */
fun Modifier.paintedGlassDisc(isDark: Boolean): Modifier = drawBehind {
    val radius = size.minDimension / 2f
    val body = if (isDark) Color.White.copy(alpha = 0.16f) else Color.White.copy(alpha = 0.80f)
    val rim = if (isDark) Color.White.copy(alpha = 0.30f) else Color.White.copy(alpha = 0.72f)

    drawCircle(color = body, radius = radius)
    drawCircle(
        brush = Brush.verticalGradient(
            0f to Color.White.copy(alpha = if (isDark) 0.30f else 0.92f),
            0.55f to Color.White.copy(alpha = 0.08f),
            1f to Color.Transparent,
            startY = 0f,
            endY = size.height
        ),
        radius = radius
    )
    drawCircle(
        color = rim,
        radius = radius - 0.7.dp.toPx(),
        style = Stroke(width = 1.3.dp.toPx())
    )
}
