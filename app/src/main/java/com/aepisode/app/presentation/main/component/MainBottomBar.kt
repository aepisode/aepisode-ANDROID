package com.aepisode.app.presentation.main.component

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.aepisode.app.core.navigation.Route
import com.aepisode.app.presentation.main.MainTab

/**
 * 현재 화면과 일치하는 탭을 선택 상태로 표시합니다.
 *
 * @param selectedTab 현재 표시 중인 시작 화면에 해당하는 탭입니다.
 * @param onTabSelected 선택한 탭의 키를 전달합니다. 탭의 이동 기록은 호출자가 관리합니다.
 * @param modifier 하단 바 전체에 적용할 Modifier입니다.
 */
@Composable
internal fun MainBottomBar(
    selectedTab: MainTab,
    onTabSelected: (Route.Tab) -> Unit,
    modifier: Modifier = Modifier,
) {
    NavigationBar(modifier = modifier) {
        MainTab.entries.forEach { tab ->
            NavigationBarItem(
                selected = tab == selectedTab,
                onClick = { onTabSelected(tab.route) },
                icon = { Icon(painterResource(tab.iconRes), contentDescription = null) },
                label = { Text(tab.title) },
            )
        }
    }
}
