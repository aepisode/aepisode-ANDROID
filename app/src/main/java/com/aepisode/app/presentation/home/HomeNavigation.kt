package com.aepisode.app.presentation.home

import androidx.navigation3.runtime.EntryProviderScope
import com.aepisode.app.core.navigation.Navigator
import com.aepisode.app.core.navigation.Route

/**
 * 홈에서 동화 모음 탭으로 전환하거나 선택한 동화를 재생합니다.
 *
 * @param navigator 메인 화면의 이동 상태를 공유하는 처리기입니다.
 */
internal fun EntryProviderScope<Route>.homeEntries(navigator: Navigator) {
    entry<Route.Home> {
        HomeRoute(
            onStoryCollectionClick = { navigator.selectTab(Route.StoryCollection) },
            onStoryClick = { storyId -> navigator.navigateTo(Route.StoryPlayer(storyId)) },
        )
    }
}
