package com.aepisode.app.core.designsystem.theme

import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf

val LocalAepisodeColors = staticCompositionLocalOf { defaultAepisodeColors }
val LocalAepisodeTypography = staticCompositionLocalOf { defaultAepisodeTypography }

@Composable
fun AepisodeTheme(
    colors: AepisodeColors = defaultAepisodeColors,
    typography: AepisodeTypography = defaultAepisodeTypography,
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = colors.primaryNormal,
            onPrimary = colors.labelDefault,
            background = colors.backgroundDefault,
            onBackground = colors.labelDefault,
            surface = colors.backgroundWhite,
            onSurface = colors.labelDefault,
            surfaceContainerLowest = colors.backgroundWhite,
            surfaceContainerLow = colors.backgroundWhite,
            surfaceContainer = colors.backgroundWhite,
            surfaceContainerHigh = colors.backgroundWhite,
            surfaceContainerHighest = colors.backgroundWhite,
            error = colors.statusError,
        ),
    ) {
        CompositionLocalProvider(
            LocalAepisodeColors provides colors,
            LocalAepisodeTypography provides typography,
            LocalContentColor provides colors.labelDefault,
        ) {
            content()
        }
    }
}

object AepisodeTheme {
    val colors: AepisodeColors
        @Composable get() = LocalAepisodeColors.current
    val typography: AepisodeTypography
        @Composable get() = LocalAepisodeTypography.current
}
