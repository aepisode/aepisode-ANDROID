package com.aepisode.app.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.saveable.rememberSerializable
import androidx.navigation3.runtime.NavBackStack
import kotlinx.serialization.Serializable

/**
 * 인증 화면과 탭별 이동 기록을 저장하고 복원합니다.
 *
 * 최상위 Composable에서 한 번 호출하고 반환값을 [rememberNavigator]에 전달합니다.
 * 복원할 상태가 없으면 [Route.Splash]에서 시작합니다.
 */
@Composable
fun rememberNavigationState(): NavigationState =
    rememberSerializable(serializer = NavigationState.serializer()) { NavigationState() }

/**
 * 인증 흐름과 세 탭의 이동 기록을 관리합니다.
 *
 * UI에서는 [backStack]을 읽고 이동 요청은 [Navigator]에 전달합니다.
 * 탭을 전환해도 각 탭에서 마지막으로 열었던 화면은 유지됩니다.
 */
@Serializable
class NavigationState internal constructor(
    internal val root: NavBackStack<Route> = NavBackStack(Route.Splash),
    internal val home: NavBackStack<Route> = NavBackStack(Route.Home),
    internal val collection: NavBackStack<Route> = NavBackStack(Route.StoryCollection),
    internal val myPage: NavBackStack<Route> = NavBackStack(Route.MyPage),
) {
    /** 상세 화면에서도 유지되는 선택 탭입니다. 스플래시, 로그인, 온보딩 중에는 `null`입니다. */
    val currentTab: Route.Tab?
        get() = root.last() as? Route.Tab

    internal val activeStack: NavBackStack<Route>
        get() =
            when (currentTab) {
                Route.Home -> home
                Route.StoryCollection -> collection
                Route.MyPage -> myPage
                null -> root
            }

    /** 현재 표시할 인증 흐름 또는 선택된 탭의 이동 기록입니다. NavDisplay에 전달합니다. */
    val backStack: List<Route>
        get() = activeStack

    /** 현재 표시 중인 화면입니다. 하단 바와 동화 만들기 버튼의 노출 여부를 판단할 때 사용합니다. */
    val currentRoute: Route
        get() = backStack.last()
}
