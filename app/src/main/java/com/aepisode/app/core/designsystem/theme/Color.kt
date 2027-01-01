package com.aepisode.app.core.designsystem.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// Primitive Color (피그마 변수 > Primitive Color)
// Semantic에서 쓰는 색만 정의합니다. 필요한 색이 생기면 피그마 값을 보고 추가하는 방향입니다!
// Common
private val Black = Color(0xFF000000)
private val White = Color(0xFFFFFFFF)

// Yellow
private val Yellow75 = Color(0xFFF5A900)
private val Yellow80 = Color(0xFFFEB800)
private val Yellow85 = Color(0xFFFFCD61)
private val Yellow90 = Color(0xFFFFE09C)
private val Yellow95 = Color(0xFFFFF1D0)

// Red
private val Red60 = Color(0xFFE74F4B)
private val Red70 = Color(0xFFFA847A)
private val Red95 = Color(0xFFFFEFED)

// Orange
private val Orange70 = Color(0xFFF8860B)

// Green
private val Green60 = Color(0xFF63A83C)

// Cream
private val Cream70 = Color(0xFFBFA782)
private val Cream85 = Color(0xFFEBDABE)
private val Cream97 = Color(0xFFFFFAF2)
private val Cream99 = Color(0xFFFFFDF9)

// Warm Gray
private val WarmGray10 = Color(0xFF1B1611)
private val WarmGray40 = Color(0xFF645953)
private val WarmGray60 = Color(0xFF978E87)
private val WarmGray70 = Color(0xFFB5ADA8)
private val WarmGray80 = Color(0xFFD1CBC8)
private val WarmGray90 = Color(0xFFEDE8E6)

/**
 * 피그마 디자인시스템 > Semantic Color 기준의 용도별 색상입니다.
 * 화면에서는 Primitive 대신 이 이름으로 사용합니다. (예: AepisodeTheme.colors.primaryNormal)
 */
@Immutable
data class AepisodeColors(
    // Primary
    val primaryLight: Color,
    val primaryNormal: Color,
    val primaryStrong: Color,
    val primaryHeavy: Color,
    // Text
    val textDefault: Color,
    val textSecondary: Color,
    val textHint: Color,
    val textDisabled: Color,
    // Icon
    val iconDefault: Color,
    val iconSecondary: Color,
    // Interaction
    val interactionInactive: Color,
    val interactionDisabled: Color,
    // Line
    val lineBorder: Color,
    val lineDivider: Color,
    val lineFelt: Color,
    val lineStrong: Color,
    val lineCream: Color,
    val lineWarn: Color,
    val lineActive: Color,
    // Status
    val statusSuccess: Color,
    val statusWarning: Color,
    val statusError: Color,
    // Background
    val backgroundWhite: Color,
    val backgroundDefault: Color,
    val backgroundSubtle: Color,
    val backgroundWarn: Color,
    // Common
    val black: Color,
    val white: Color,
)

val defaultAepisodeColors = AepisodeColors(
    primaryLight = Yellow90,
    primaryNormal = Yellow85,
    primaryStrong = Yellow80,
    primaryHeavy = Yellow75,
    textDefault = WarmGray10,
    textSecondary = WarmGray40,
    textHint = WarmGray60,
    textDisabled = WarmGray70,
    iconDefault = WarmGray10,
    iconSecondary = WarmGray40,
    interactionInactive = White,
    interactionDisabled = WarmGray90,
    lineBorder = WarmGray80,
    lineDivider = WarmGray90,
    lineFelt = Yellow95,
    lineStrong = WarmGray70,
    lineCream = Cream85,
    lineWarn = Red70,
    lineActive = Cream70,
    statusSuccess = Green60,
    statusWarning = Orange70,
    statusError = Red60,
    backgroundWhite = White,
    backgroundDefault = Cream99,
    backgroundSubtle = Cream97,
    backgroundWarn = Red95,
    black = Black,
    white = White,
)

@Preview(showBackground = true, widthDp = 600)
@Composable
private fun AepisodeColorPreview() {
    AepisodeTheme {
        val colors = AepisodeTheme.colors
        val colorGroups = listOf(
            "Primary" to listOf(
                "Light" to colors.primaryLight,
                "Normal" to colors.primaryNormal,
                "Strong" to colors.primaryStrong,
                "Heavy" to colors.primaryHeavy,
            ),
            "Text" to listOf(
                "Default" to colors.textDefault,
                "Secondary" to colors.textSecondary,
                "Hint" to colors.textHint,
                "Disabled" to colors.textDisabled,
            ),
            "Icon" to listOf(
                "Default" to colors.iconDefault,
                "Secondary" to colors.iconSecondary,
            ),
            "Interaction" to listOf(
                "Inactive" to colors.interactionInactive,
                "Disabled" to colors.interactionDisabled,
            ),
            "Line" to listOf(
                "Border" to colors.lineBorder,
                "Divider" to colors.lineDivider,
                "Felt" to colors.lineFelt,
                "Strong" to colors.lineStrong,
                "Cream" to colors.lineCream,
                "Warn" to colors.lineWarn,
                "Active" to colors.lineActive,
            ),
            "Status" to listOf(
                "Success" to colors.statusSuccess,
                "Warning" to colors.statusWarning,
                "Error" to colors.statusError,
            ),
            "Background" to listOf(
                "White" to colors.backgroundWhite,
                "Default" to colors.backgroundDefault,
                "Subtle" to colors.backgroundSubtle,
                "Warn" to colors.backgroundWarn,
            ),
        )

        Column(
            modifier = Modifier
                .background(colors.backgroundWhite)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            colorGroups.forEach { (groupName, items) ->
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(text = groupName, style = AepisodeTheme.typography.body16B)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items.forEach { (name, color) ->
                            Column {
                                Box(
                                    modifier = Modifier
                                        .size(64.dp)
                                        .background(color = color, shape = RoundedCornerShape(8.dp))
                                        .border(
                                            width = 1.dp, color = colors.lineDivider, shape = RoundedCornerShape(8.dp)
                                        ),
                                )
                                Text(text = name, style = AepisodeTheme.typography.caption12R)
                            }
                        }
                    }
                }
            }
        }
    }
}
