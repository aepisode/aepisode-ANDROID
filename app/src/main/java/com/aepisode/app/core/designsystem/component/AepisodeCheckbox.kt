package com.aepisode.app.core.designsystem.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aepisode.app.R
import com.aepisode.app.core.designsystem.theme.AepisodeTheme

/**
 * 약관 동의와 보호자 확인에 사용하는 기본 체크박스입니다.
 * 사용 예: AepisodeCheckbox(checked = isChecked, onCheckedChange = { isChecked = it })
 *
 * @param checked 현재 체크 여부
 * @param onCheckedChange 눌렀을 때 바뀔 체크 여부를 전달하는 콜백
 * @param modifier 배치에 적용할 Modifier
 */
@Composable
fun AepisodeCheckbox(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    val icon = if (checked) R.drawable.ic_checkbox_on else R.drawable.ic_checkbox_off

    Box(
        modifier =
            modifier
                .size(24.dp)
                .toggleable(
                    value = checked,
                    interactionSource = null,
                    indication = ripple(bounded = false, radius = 20.dp),
                    role = Role.Checkbox,
                    onValueChange = onCheckedChange,
                ),
        contentAlignment = Alignment.Center,
    ) {
        Image(
            painter = painterResource(icon),
            contentDescription = null,
            modifier = Modifier.requiredSize(40.dp),
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun AepisodeCheckboxPreview() {
    AepisodeTheme {
        var checked by remember { mutableStateOf(false) }

        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            AepisodeCheckbox(checked = false, onCheckedChange = {})
            AepisodeCheckbox(checked = true, onCheckedChange = {})
            AepisodeCheckbox(checked = checked, onCheckedChange = { checked = it })
        }
    }
}
