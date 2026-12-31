package com.aepisode.app.core.designsystem.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.aepisode.app.BuildConfig

/**
 * 실제 화면 구현 전 이동 경로를 검증하는 임시 콘텐츠입니다.
 *
 * @param title 모든 빌드에 표시할 화면 이름입니다.
 * @param actions 디버그 빌드에서만 구성할 이동 버튼입니다. 실제 인증이나 API 요청을 수행하지 않습니다.
 */
@Composable
internal fun DebugNavigationContent(
    title: String,
    actions: @Composable () -> Unit,
) {
    Column(
        modifier = Modifier.verticalScroll(rememberScrollState()).padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(title)
        if (BuildConfig.DEBUG) actions()
    }
}

/**
 * [DebugNavigationContent] 안에서 화면 전환을 시험합니다.
 *
 * @param label 시험할 경로 또는 완료 이벤트입니다.
 * @param onClick 해당 화면에 전달된 이동 콜백입니다.
 */
@Composable
internal fun DebugNavigationButton(
    label: String,
    onClick: () -> Unit,
) {
    Button(onClick = onClick) { Text(label) }
}
