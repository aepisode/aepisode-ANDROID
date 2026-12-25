package com.aepisode.app.core.common.extension

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier

/**
 * 리플 없이 클릭 이벤트를 처리하는 Modifier를 반환합니다.
 *
 * @param onClick 클릭 시 실행할 콜백
 * @param enabled 클릭 활성화 여부
 */
@Composable
fun Modifier.noRippleClickable(
    onClick: () -> Unit,
    enabled: Boolean = true,
): Modifier =
    this.clickable(
        indication = null,
        interactionSource = remember { MutableInteractionSource() },
        onClick = onClick,
        enabled = enabled,
    )
