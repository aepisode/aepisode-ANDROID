package com.aepisode.app.core.designsystem.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aepisode.app.R
import com.aepisode.app.core.designsystem.theme.AepisodeTheme

/**
 * 약관 동의 화면에서 약관 하나를 보여주는 체크박스 항목입니다.
 *
 * @param title 약관 제목
 * @param checked 현재 동의 여부
 * @param onCheckedChange 체크박스를 눌렀을 때 바뀔 동의 여부를 전달하는 콜백
 * @param modifier 배치에 적용할 Modifier
 * @param caption 제목 아래에 보여줄 설명으로, 없으면 표시하지 않습니다.
 * @param onDetailClick 제목이나 화살표를 눌렀을 때의 동작으로, 없으면 화살표를 숨기고 제목을 눌러도 체크됩니다.
 */
@Composable
fun AgreementCheckbox(
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    caption: String? = null,
    onDetailClick: (() -> Unit)? = null,
) {
    val colors = AepisodeTheme.colors
    val typography = AepisodeTheme.typography

    Column(
        modifier =
            modifier
                .fillMaxWidth()
                .padding(top = 12.dp, bottom = if (caption == null) 20.dp else 0.dp),
        verticalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            AepisodeCheckbox(
                checked = checked,
                onCheckedChange = onCheckedChange,
                modifier = Modifier.semantics { contentDescription = title },
            )
            Row(
                modifier =
                    Modifier
                        .weight(1f)
                        .clickable {
                            if (onDetailClick != null) {
                                onDetailClick()
                            } else {
                                onCheckedChange(!checked)
                            }
                        },
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = title,
                    modifier = Modifier.weight(1f),
                    style = typography.body14Eb,
                    color = colors.textDefault,
                )
                if (onDetailClick != null) {
                    Box(
                        modifier = Modifier.size(18.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        Image(
                            painter = painterResource(R.drawable.ic_right_18),
                            contentDescription = null,
                            modifier = Modifier.requiredSize(40.dp),
                        )
                    }
                }
            }
        }
        if (caption != null) {
            Text(
                text = caption,
                modifier = Modifier.padding(start = 30.dp),
                style = typography.caption12R,
                color = colors.textSecondary,
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 350)
@Composable
private fun AgreementCheckboxPreview() {
    AepisodeTheme {
        var checked by remember { mutableStateOf(false) }

        Column(modifier = Modifier.padding(horizontal = 24.dp)) {
            AgreementCheckbox(
                title = "모두 동의 (선택 포함)",
                checked = checked,
                onCheckedChange = { checked = it },
            )
            AgreementCheckbox(
                title = "[필수] 서비스 이용약관",
                checked = true,
                onCheckedChange = {},
                onDetailClick = {},
            )
            AgreementCheckbox(
                title = "[필수] 외부 AI 서비스 정보 전송",
                checked = false,
                onCheckedChange = {},
                caption = "약관 설명이 들어가는 자리예요.\n두 줄 이상도 보여줄 수 있어요.",
                onDetailClick = {},
            )
        }
    }
}
