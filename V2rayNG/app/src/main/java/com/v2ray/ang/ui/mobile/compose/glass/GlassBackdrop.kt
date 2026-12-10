package com.v2ray.ang.ui.mobile.compose.glass

import androidx.compose.runtime.compositionLocalOf
import com.kyant.backdrop.backdrops.LayerBackdrop

/**
 * The host page's recorded glass layer, made available to descendants that want to draw themselves
 * as glass without threading the [LayerBackdrop] through every composable in between.
 *
 * Null when glass is off or below API 31: a consumer then falls back to its own flat fill instead of
 * drawing a backdrop it can never sample.
 */
val LocalGlassBackdrop = compositionLocalOf<LayerBackdrop?> { null }
