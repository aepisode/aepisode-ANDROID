package com.aepisode.app.core.designsystem.component

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.draw.innerShadow
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.semantics.error
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import com.aepisode.app.core.designsystem.theme.AepisodeTheme

private enum class TextAreaState {
    INACTIVE,
    ACTIVE,
    FILLED,
    WARN,
    DISABLED,
}

private val TopShadowColor = Color(0x171B1611)
private val BottomShadowColor = Color(0x4D1B1611)
private val InnerHighlightColor = Color(0x80FFFFFF)

/**
 * 고민 입력과 동화 대본 수정에 사용하는 여러 줄 입력 영역입니다.
 *
 * 화면에서 입력값을 관리하고 변경된 값을 다시 전달합니다.
 * 예시로 `AepisodeTextArea(value = concern, onValueChange = { concern = it }, maxLength = 300)`처럼 사용합니다.
 *
 * 글자 수는 [String.length] 기준이며 제한을 넘겨도 입력을 자르지 않습니다.
 * 제출 가능 여부와 화면별 유효성 검사는 호출부에서 처리합니다.
 *
 * @param value 현재 입력값
 * @param onValueChange 수정된 전체 입력값을 전달하는 콜백
 * @param maxLength 오류 표시 기준이 되는 최대 글자 수로 1 이상이어야 합니다.
 * @param modifier 입력 영역의 크기와 배치에 적용할 Modifier입니다. 최소 높이는 144dp이며 입력 내용에 따라 늘어납니다.
 * @param placeholder 입력값이 비어 있을 때 보여 줄 안내 문구
 * @param enabled 입력을 허용할지 여부입니다. 비활성 스타일이 오류보다 우선합니다.
 * @param isError 글자 수와 별개로 화면의 유효성 검사에서 오류가 발생했는지 여부
 * @param showCount 글자 수 표시 여부입니다. 숨겨도 초과 시 오류 스타일이 적용됩니다.
 */
@Composable
fun AepisodeTextArea(
    value: String,
    onValueChange: (String) -> Unit,
    maxLength: Int,
    modifier: Modifier = Modifier,
    placeholder: String = "예시를 누르거나 직접 입력해 주세요.",
    enabled: Boolean = true,
    isError: Boolean = false,
    showCount: Boolean = true,
) {
    require(maxLength > 0) { "최대 글자 수는 1 이상이어야 합니다." }

    var focused by remember { mutableStateOf(false) }

    TextAreaField(
        value = value,
        onValueChange = onValueChange,
        maxLength = maxLength,
        modifier = modifier.onFocusChanged { focused = it.isFocused },
        placeholder = placeholder,
        enabled = enabled,
        isError = isError,
        showCount = showCount,
        focused = focused,
    )
}

@Composable
private fun TextAreaField(
    value: String,
    onValueChange: (String) -> Unit,
    maxLength: Int,
    modifier: Modifier,
    placeholder: String,
    enabled: Boolean,
    isError: Boolean,
    showCount: Boolean,
    focused: Boolean,
) {
    val colors = AepisodeTheme.colors
    val componentColors = AepisodeTheme.componentColors
    val typography = AepisodeTheme.typography

    val exceedsLimit = value.length > maxLength
    val state =
        when {
            !enabled -> TextAreaState.DISABLED
            isError || exceedsLimit -> TextAreaState.WARN
            focused -> TextAreaState.ACTIVE
            value.isEmpty() -> TextAreaState.INACTIVE
            else -> TextAreaState.FILLED
        }

    val background =
        when (state) {
            TextAreaState.DISABLED -> componentColors.inputBgDisabled
            TextAreaState.WARN -> componentColors.inputBgWarn
            TextAreaState.ACTIVE -> componentColors.inputBgActive
            TextAreaState.INACTIVE, TextAreaState.FILLED -> componentColors.inputBgDefault
        }
    val stitch =
        when (state) {
            TextAreaState.DISABLED -> componentColors.inputStitchDisabled
            TextAreaState.WARN -> componentColors.inputStitchWarn
            TextAreaState.ACTIVE -> componentColors.inputStitchActive
            TextAreaState.INACTIVE, TextAreaState.FILLED -> componentColors.inputStitchInactive
        }
    val countColor =
        when (state) {
            TextAreaState.DISABLED -> colors.textDisabled
            TextAreaState.WARN -> colors.statusError
            else -> colors.textSecondary
        }
    val textColor =
        when (state) {
            TextAreaState.DISABLED -> colors.textDisabled
            TextAreaState.INACTIVE -> colors.textHint
            else -> colors.textDefault
        }
    val style = if (state == TextAreaState.INACTIVE) typography.body16B else typography.body16Eb

    // Figma에서 오류와 비활성 상태만 글자 수를 본문 바로 아래에 배치합니다.
    val arrangement =
        when (state) {
            TextAreaState.WARN, TextAreaState.DISABLED -> Arrangement.Top
            else -> Arrangement.SpaceBetween
        }

    BasicTextField(
        value = value,
        onValueChange = onValueChange,
        enabled = enabled,
        textStyle = style.copy(color = textColor),
        cursorBrush = SolidColor(colors.textDefault),
        modifier =
            modifier
                .fillMaxWidth()
                .heightIn(min = 144.dp)
                .textAreaSurface(background, stitch)
                .semantics {
                    if (state == TextAreaState.WARN) {
                        error(if (exceedsLimit) "최대 ${maxLength}자까지 입력할 수 있어요." else "입력 내용을 확인해 주세요.")
                    }
                },
    ) { innerTextField ->
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.End,
            verticalArrangement = arrangement,
        ) {
            Box(modifier = Modifier.fillMaxWidth()) {
                if (value.isEmpty()) {
                    Text(text = placeholder, style = style, color = textColor)
                }
                innerTextField()
            }
            if (showCount) {
                Text(
                    text = "${value.length}/$maxLength",
                    modifier = Modifier.padding(top = 8.dp),
                    style = typography.caption12R,
                    color = countColor,
                )
            }
        }
    }
}

/**
 * 입력 영역에 둥근 배경과 안팎의 그림자, 바느질 모양의 점선 테두리를 그립니다.
 *
 * @param background 입력 영역의 배경색
 * @param stitch 안쪽 점선 테두리의 색상
 */
private fun Modifier.textAreaSurface(
    background: Color,
    stitch: Color,
): Modifier {
    val shape = RoundedCornerShape(4.dp)
    return this
        // TODO: 용도별 Effect Style이 확정되면 아래 그림자 효과를 디자인 시스템 공통 Modifier로 교체합니다.
        .dropShadow(shape, Shadow(1.5.dp, TopShadowColor, offset = DpOffset(0.dp, (-1).dp)))
        .dropShadow(shape, Shadow(1.dp, BottomShadowColor, offset = DpOffset(0.dp, 2.dp)))
        .background(background, shape)
        .innerShadow(shape, Shadow(6.dp, InnerHighlightColor, offset = DpOffset(0.dp, 2.dp)))
        .drawWithCache {
            val inset = 4.dp.toPx()
            val strokeWidth = 1.dp.toPx()
            val dashLength = 4.dp.toPx()
            val dashGap = 4.dp.toPx()
            val start = inset + strokeWidth / 2
            val stroke =
                Stroke(
                    width = strokeWidth,
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(dashLength, dashGap)),
                )

            onDrawBehind {
                drawRect(
                    color = stitch,
                    topLeft = Offset(start, start),
                    size = Size(size.width - 2 * start, size.height - 2 * start),
                    style = stroke,
                )
            }
        }
}

private const val PREVIEW_CONCERN = "아이가 잠들기 전에 자꾸 놀고 싶어 해요."
private const val PREVIEW_SCRIPT =
    "토끼는 이불 속으로 쏙 들어갔어요.\n“달님도 이제 잘 시간이에요?”\n" +
        "창밖의 달님이 빙그레 웃었어요.\n“네가 눈을 감으면 나도 쉴 거란다.”\n토끼는 두 눈을 살며시 감았어요."

@Composable
private fun TextAreaPreviewGroup(content: @Composable () -> Unit) {
    AepisodeTheme {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            content()
        }
    }
}

@Composable
private fun FocusedTextAreaPreview(
    value: String = "",
    maxLength: Int = 300,
) {
    TextAreaField(
        value = value,
        onValueChange = {},
        maxLength = maxLength,
        modifier = Modifier,
        placeholder = "예시를 누르거나 직접 입력해 주세요.",
        enabled = true,
        isError = false,
        showCount = true,
        focused = true,
    )
}

@Preview(name = "01 기본 · 포커스 · 입력 완료 · 오류 · 비활성", showBackground = true, widthDp = 390)
@Preview(
    name = "01 다크 모드 · 기본 5가지 상태",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true,
    backgroundColor = 0xFF121212,
    widthDp = 390,
)
@Composable
private fun AepisodeTextAreaPreview() {
    TextAreaPreviewGroup {
        AepisodeTextArea(value = "", onValueChange = {}, maxLength = 300)
        FocusedTextAreaPreview()
        AepisodeTextArea(value = PREVIEW_CONCERN, onValueChange = {}, maxLength = 300)
        AepisodeTextArea(value = "", onValueChange = {}, maxLength = 300, isError = true)
        AepisodeTextArea(value = "", onValueChange = {}, maxLength = 300, enabled = false)
    }
}

@Preview(name = "02 입력 중 · 제한 직전 · 정확히 일치 · 한 글자 초과", showBackground = true, widthDp = 390)
@Composable
private fun TextAreaLimitPreview() {
    TextAreaPreviewGroup {
        val limit = PREVIEW_CONCERN.length
        FocusedTextAreaPreview(value = PREVIEW_CONCERN.dropLast(1), maxLength = limit)
        FocusedTextAreaPreview(value = PREVIEW_CONCERN, maxLength = limit)
        FocusedTextAreaPreview(value = "$PREVIEW_CONCERN!", maxLength = limit)
    }
}

@Preview(name = "03 대본 수정 · 줄바꿈 · 높이 확장 · 초과", showBackground = true, widthDp = 390)
@Composable
private fun TextAreaScriptPreview() {
    TextAreaPreviewGroup {
        AepisodeTextArea(value = "달님과 토끼\n첫 번째 밤", onValueChange = {}, maxLength = 100)
        AepisodeTextArea(value = PREVIEW_SCRIPT, onValueChange = {}, maxLength = 500)
        AepisodeTextArea(value = PREVIEW_SCRIPT, onValueChange = {}, maxLength = 50)
    }
}

@Preview(name = "04 입력값 검증 오류 · 비활성 · 오류와 비활성 중첩", showBackground = true, widthDp = 390)
@Composable
private fun TextAreaValidationPreview() {
    TextAreaPreviewGroup {
        AepisodeTextArea(value = PREVIEW_CONCERN, onValueChange = {}, maxLength = 300, isError = true)
        AepisodeTextArea(value = PREVIEW_CONCERN, onValueChange = {}, maxLength = 300, enabled = false)
        AepisodeTextArea(value = PREVIEW_CONCERN, onValueChange = {}, maxLength = 10, enabled = false)
    }
}

@Preview(name = "05 글자 수 숨김 · 안내 문구 · 입력 완료 · 초과", showBackground = true, widthDp = 390)
@Composable
private fun TextAreaWithoutCountPreview() {
    TextAreaPreviewGroup {
        AepisodeTextArea(
            value = "",
            onValueChange = {},
            maxLength = 500,
            placeholder = "아이에게 들려줄 이야기를 입력해 주세요.",
            showCount = false,
        )
        AepisodeTextArea(value = PREVIEW_SCRIPT, onValueChange = {}, maxLength = 500, showCount = false)
        AepisodeTextArea(value = PREVIEW_CONCERN, onValueChange = {}, maxLength = 10, showCount = false)
    }
}

@Preview(name = "06 좁은 화면 · 큰 글씨 · 자동 줄바꿈", showBackground = true, widthDp = 320, fontScale = 1.5f)
@Composable
private fun TextAreaLargeFontPreview() {
    TextAreaPreviewGroup {
        AepisodeTextArea(value = "", onValueChange = {}, maxLength = 300)
        AepisodeTextArea(
            value = "$PREVIEW_CONCERN 잠자리에 드는 시간을 즐겁게 만들어 주고 싶어요.",
            onValueChange = {},
            maxLength = 300,
        )
    }
}

@Preview(name = "07 직접 입력 테스트 · 20자 제한", showBackground = true, widthDp = 390)
@Composable
private fun TextAreaInteractivePreview() {
    TextAreaPreviewGroup {
        var value by remember { mutableStateOf("") }
        AepisodeTextArea(value = value, onValueChange = { value = it }, maxLength = 20)
    }
}
