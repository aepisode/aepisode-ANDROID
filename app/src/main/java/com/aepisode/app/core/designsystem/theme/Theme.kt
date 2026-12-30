package com.aepisode.app.core.designsystem.theme

import androidx.compose.material3.LocalContentColor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf

val LocalAepisodeColors = staticCompositionLocalOf { defaultAepisodeColors }
val LocalAepisodeTypography = staticCompositionLocalOf { defaultAepisodeTypography }

@Composable
fun AepisodeANDROIDTheme(
    colors: AepisodeColors = defaultAepisodeColors,
    typography: AepisodeTypography = defaultAepisodeTypography,
    content: @Composable () -> Unit,
) {
    CompositionLocalProvider(
        LocalAepisodeColors provides colors,
        LocalAepisodeTypography provides typography,
        LocalContentColor provides colors.labelDefault,
    ) {
    content()
    }
}

object AepisodeTheme {
    val colors: AepisodeColors
        @Composable get() = LocalAepisodeColors.current
    val typography: AepisodeTypography
        @Composable get() = LocalAepisodeTypography.current
}
