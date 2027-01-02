package com.aepisode.app.core.designsystem.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview

/**
 * 피그마 디자인시스템 2.0 > Component Styles 기준의 컴포넌트별 색상입니다.
 * 피그마처럼 Primitive가 아니라 Semantic 색을 가리킵니다. (예: btn bg Normal = Primary/Strong)
 * 사용 예: AepisodeTheme.componentColors.btnBgNormal
 */
@Immutable
data class AepisodeComponentColors(
    // btn bg
    val btnBgNormal: Color,
    val btnBgLight: Color,
    val btnBgCream: Color,
    val btnBgDisabled: Color,
    // btn stitch
    val btnStitchNormal: Color,
    val btnStitchLight: Color,
    val btnStitchCream: Color,
    val btnStitchDisabled: Color,
    // input bg
    val inputBgDisabled: Color,
    val inputBgDefault: Color,
    val inputBgActive: Color,
    val inputBgWarn: Color,
    // input stitch
    val inputStitchDisabled: Color,
    val inputStitchInactive: Color,
    val inputStitchActive: Color,
    val inputStitchWarn: Color,
)

fun aepisodeComponentColors(colors: AepisodeColors) = AepisodeComponentColors(
    btnBgNormal = colors.primaryStrong,
    btnBgLight = colors.primaryNormal,
    btnBgCream = colors.backgroundSubtle,
    btnBgDisabled = colors.interactionDisabled,
    btnStitchNormal = colors.primaryLight,
    btnStitchLight = colors.lineFelt,
    btnStitchCream = colors.lineCream,
    btnStitchDisabled = colors.lineBorder,
    inputBgDisabled = colors.interactionDisabled,
    inputBgDefault = colors.interactionInactive,
    inputBgActive = colors.backgroundSubtle,
    inputBgWarn = colors.backgroundWarn,
    inputStitchDisabled = colors.lineStrong,
    inputStitchInactive = colors.lineDivider,
    inputStitchActive = colors.lineActive,
    inputStitchWarn = colors.lineWarn,
)

val defaultAepisodeComponentColors = aepisodeComponentColors(defaultAepisodeColors)

@Preview(showBackground = true, widthDp = 400)
@Composable
private fun AepisodeComponentColorPreview() {
    AepisodeTheme {
        val colors = AepisodeTheme.componentColors
        val colorGroups = listOf(
            "btn bg" to listOf(
                "Normal" to colors.btnBgNormal,
                "Light" to colors.btnBgLight,
                "Cream" to colors.btnBgCream,
                "Disabled" to colors.btnBgDisabled,
            ),
            "btn stitch" to listOf(
                "Normal" to colors.btnStitchNormal,
                "Light" to colors.btnStitchLight,
                "Cream" to colors.btnStitchCream,
                "Disabled" to colors.btnStitchDisabled,
            ),
            "input bg" to listOf(
                "Disabled" to colors.inputBgDisabled,
                "Default" to colors.inputBgDefault,
                "Active" to colors.inputBgActive,
                "Warn" to colors.inputBgWarn,
            ),
            "input stitch" to listOf(
                "Disabled" to colors.inputStitchDisabled,
                "Inactive" to colors.inputStitchInactive,
                "Active" to colors.inputStitchActive,
                "Warn" to colors.inputStitchWarn,
            ),
        )
        ColorGroupPreview(colorGroups)
    }
}
