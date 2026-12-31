package com.aepisode.app.presentation.main.component

import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/**
 * 홈과 동화 모음에서 사용하는 동화 만들기 버튼입니다.
 *
 * @param onClick 현재 탭에서 동화 생성 화면을 여는 콜백입니다.
 * @param modifier 버튼 전체에 적용할 Modifier입니다.
 */
@Composable
internal fun MainFloatingActionButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    ExtendedFloatingActionButton(onClick = onClick, modifier = modifier) {
        Text("+ 동화 만들기")
    }
}
