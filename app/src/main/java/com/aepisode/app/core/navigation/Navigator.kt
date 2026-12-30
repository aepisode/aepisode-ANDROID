package com.aepisode.app.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember

/**
 * 같은 [state]를 사용하는 동안 [Navigator] 인스턴스를 재사용합니다.
 *
 * @param state [rememberNavigationState]로 생성한 화면 표시용 상태입니다.
 */
@Composable
fun rememberNavigator(state: NavigationState): Navigator = remember(state) { Navigator(state) }

/**
 * 인증 전환과 탭별 화면 이동을 처리합니다.
 *
 * 각 화면에는 필요한 이동만 콜백으로 전달합니다.
 * 예를 들어 설정을 여는 콜백은 `onSettingClick = { navigator.navigateTo(Route.Setting) }`으로 연결합니다.
 *
 * @param state 이동 결과를 반영할 상태입니다. 화면 표시와 동일한 인스턴스를 사용합니다.
 */
class Navigator(
    private val state: NavigationState,
) {
    /**
     * 스플래시를 인증 결과에 맞는 시작 화면으로 교체합니다.
     * 이미 다른 화면으로 이동했다면 늦게 도착한 인증 결과를 무시합니다.
     *
     * @param isSignedIn 자동 로그인에 성공했으면 true입니다.
     */
    fun finishSplash(isSignedIn: Boolean) {
        if (state.currentRoute != Route.Splash) return
        if (isSignedIn) enterMain() else returnToLogin()
    }

    /** 로그인 화면에서만 온보딩을 엽니다. 뒤로가기로 로그인 화면에 돌아올 수 있습니다. */
    fun openOnboarding() {
        if (state.currentRoute == Route.Login) state.root.add(Route.Onboarding)
    }

    /** 인증 완료 후 홈에서 시작합니다. 모든 탭의 상세 이동 기록이 초기화되므로 탭 전환에는 [selectTab]을 사용합니다. */
    fun enterMain() = resetTo(Route.Home)

    /** 로그아웃이나 회원 탈퇴가 끝나면 모든 탭의 상세 이동 기록을 지우고 로그인 화면으로 돌아갑니다. */
    fun returnToLogin() = resetTo(Route.Login)

    /**
     * 선택한 탭에서 마지막으로 열었던 화면을 보여줍니다.
     *
     * 인증 중이거나 현재 탭을 다시 선택하면 이동 기록을 변경하지 않습니다.
     *
     * @param tab 전환할 하단 탭입니다.
     */
    fun selectTab(tab: Route.Tab) {
        if (state.currentTab != null && state.currentTab != tab) state.root[0] = tab
    }

    /**
     * 현재 탭에서 상세 화면을 엽니다.
     *
     * 인증 중이거나 현재 화면과 이동 인자가 모두 동일하면 요청을 무시합니다.
     *
     * @param route 화면을 식별하는 키와 이동에 필요한 인자입니다.
     */
    fun navigateTo(route: Route.Detail) {
        if (state.currentTab != null && state.currentRoute != route) state.activeStack.add(route)
    }

    /**
     * 완료된 상세 화면을 [route]로 교체해 뒤로가기로 완료 단계에 다시 진입하는 것을 막습니다.
     *
     * @param expected 요청을 보낸 화면입니다. 이전 화면에서 늦게 도착한 결과는 무시합니다.
     * @param route 같은 탭에서 이어서 표시할 상세 화면입니다.
     */
    fun replaceCurrent(
        expected: Route.Detail,
        route: Route.Detail,
    ) {
        if (state.currentRoute != expected) return
        val stack = state.activeStack
        stack[stack.lastIndex] = route
    }

    /**
     * 동화 제작이나 감상을 마치고 동화 모음의 시작 화면을 엽니다.
     * 원래 탭에 완료 화면을 남기지 않으며, 동화 모음에서 진입한 경우에도 중복으로 쌓지 않습니다.
     *
     * @param source 완료 이벤트를 보낸 화면입니다.
     */
    fun finishToCollection(source: Route.Detail) {
        if (state.currentRoute != source) return
        val stack = state.activeStack
        stack.removeAt(stack.lastIndex)
        val collection = state.collection
        if (collection.size > 1) collection.subList(1, collection.size).clear()
        selectTab(Route.StoryCollection)
    }

    /**
     * 뒤로가기를 요청한 [source]가 현재 화면일 때만 한 단계 뒤로 이동합니다.
     *
     * 동화 모음이나 마이페이지의 시작 화면에서는 홈 탭의 마지막 화면으로 돌아갑니다.
     *
     * @param source 콜백을 등록할 때의 화면 키입니다. 이전 화면에서 늦게 도착한 요청은 무시합니다.
     * @return 화면을 이동하면 `true`, 키가 다르거나 앱에서 처리할 이동이 없으면 `false`입니다.
     */
    fun goBack(source: Route): Boolean {
        if (state.currentRoute != source) return false

        val stack = state.activeStack
        when {
            stack.size > 1 -> stack.removeAt(stack.lastIndex)
            state.currentTab != null && state.currentTab != Route.Home -> selectTab(Route.Home)
            else -> return false
        }
        return true
    }

    /**
     * 인증 상태 전환 시 모든 탭의 상세 화면 이동 기록을 초기화합니다.
     *
     * 각 탭의 시작 화면은 유지하며, 루트의 시작 화면을 지정한 Route로 변경합니다.
     *
     * @param route 초기화 이후 표시할 시작 화면입니다.
     */
    private fun resetTo(route: Route) {
        with(state) {
            listOf(root, home, collection, myPage).forEach { stack ->
                if (stack.size > 1) stack.subList(1, stack.size).clear()
            }
            root[0] = route
        }
    }
}
