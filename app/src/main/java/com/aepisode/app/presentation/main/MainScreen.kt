package com.aepisode.app.presentation.main

import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.aepisode.app.core.navigation.Route
import com.aepisode.app.core.navigation.rememberNavigationState
import com.aepisode.app.core.navigation.rememberNavigator
import com.aepisode.app.presentation.main.component.MainBottomBar
import com.aepisode.app.presentation.main.component.MainFloatingActionButton

/**
 * 앱의 이동 상태를 소유하고 현재 화면에 맞춰 공통 UI를 표시합니다.
 *
 * 상세 화면에서도 선택된 탭은 유지되므로 하단 바와 FAB는 현재 화면을 기준으로 표시합니다.
 * 각 화면에는 시스템 영역과 하단 바 여백이 이미 적용됩니다.
 */
@Composable
internal fun MainScreen() {
    val state = rememberNavigationState()
    val navigator = rememberNavigator(state)
    val tab = MainTab.from(state.currentRoute)

    Scaffold(
        bottomBar = {
            if (tab != null) {
                MainBottomBar(selectedTab = tab, onTabSelected = navigator::selectTab)
            }
        },
        floatingActionButton = {
            if (tab?.showFab == true) {
                MainFloatingActionButton(onClick = { navigator.navigateTo(Route.StoryCreation) })
            }
        },
    ) { innerPadding ->
        MainNavDisplay(
            state = state,
            navigator = navigator,
            modifier =
                Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .consumeWindowInsets(innerPadding),
        )
    }
}
