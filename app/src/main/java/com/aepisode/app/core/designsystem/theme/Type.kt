package com.aepisode.app.core.designsystem.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.aepisode.app.R

private val nanumSquareRound = FontFamily(
    Font(R.font.nanum_square_round_regular, FontWeight.Normal),
    Font(R.font.nanum_square_round_bold, FontWeight.Bold),
    Font(R.font.nanum_square_round_extrabold, FontWeight.ExtraBold),
)

@Immutable
data class AepisodeTypography(
    // Title 24
    val title24Eb: TextStyle,
    val title24B: TextStyle,
    val title24R: TextStyle,
    // Heading 22
    val heading22Eb: TextStyle,
    val heading22B: TextStyle,
    val heading22R: TextStyle,
    // Headline 20
    val headline20Eb: TextStyle,
    val headline20B: TextStyle,
    val headline20R: TextStyle,
    // Headline 18
    val headline18Eb: TextStyle,
    val headline18B: TextStyle,
    val headline18R: TextStyle,
    // Body 16
    val body16Eb: TextStyle,
    val body16B: TextStyle,
    val body16R: TextStyle,
    // Body 14
    val body14Eb: TextStyle,
    val body14B: TextStyle,
    val body14R: TextStyle,
    // Caption 12
    val caption12Eb: TextStyle,
    val caption12B: TextStyle,
    val caption12R: TextStyle,
)

private fun style(
    weight: FontWeight,
    size: Int,
    lineHeight: Int,
    letterSpacing: Double,
) = TextStyle(
    fontFamily = nanumSquareRound,
    fontWeight = weight,
    fontSize = size.sp,
    lineHeight = lineHeight.sp,
    letterSpacing = letterSpacing.em,
    color = defaultAepisodeColors.labelDefault,
)

val defaultAepisodeTypography = AepisodeTypography(
    title24Eb = style(FontWeight.ExtraBold, 24, 32, -0.02),
    title24B = style(FontWeight.Bold, 24, 32, -0.02),
    title24R = style(FontWeight.Normal, 24, 32, -0.02),
    heading22Eb = style(FontWeight.ExtraBold, 22, 30, -0.02),
    heading22B = style(FontWeight.Bold, 22, 30, -0.02),
    heading22R = style(FontWeight.Normal, 22, 30, -0.02),
    headline20Eb = style(FontWeight.ExtraBold, 20, 28, -0.01),
    headline20B = style(FontWeight.Bold, 20, 28, -0.01),
    headline20R = style(FontWeight.Normal, 20, 28, -0.01),
    headline18Eb = style(FontWeight.ExtraBold, 18, 26, 0.0),
    headline18B = style(FontWeight.Bold, 18, 26, 0.0),
    headline18R = style(FontWeight.Normal, 18, 26, 0.0),
    body16Eb = style(FontWeight.ExtraBold, 16, 24, 0.01),
    body16B = style(FontWeight.Bold, 16, 24, 0.01),
    body16R = style(FontWeight.Normal, 16, 24, 0.01),
    body14Eb = style(FontWeight.ExtraBold, 14, 20, 0.01),
    body14B = style(FontWeight.Bold, 14, 20, 0.01),
    body14R = style(FontWeight.Normal, 14, 20, 0.01),
    caption12Eb = style(FontWeight.ExtraBold, 12, 16, 0.03),
    caption12B = style(FontWeight.Bold, 12, 16, 0.03),
    caption12R = style(FontWeight.Normal, 12, 16, 0.03),
)
