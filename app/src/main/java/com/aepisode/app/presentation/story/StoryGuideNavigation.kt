package com.aepisode.app.presentation.story

import androidx.navigation3.runtime.EntryProviderScope
import com.aepisode.app.core.navigation.Navigator
import com.aepisode.app.core.navigation.Route
import com.aepisode.app.presentation.story.storyguide.StoryGuideDetailRoute
import com.aepisode.app.presentation.story.storyguide.StoryGuideRoute

/**
 * 목록과 재생 완료 화면에서 같은 상세 화면을 사용합니다. 뒤로가기는 현재 탭의 이전 화면으로 복귀합니다.
 *
 * @param navigator 메인 화면의 이동 상태를 공유하는 처리기입니다.
 */
internal fun EntryProviderScope<Route>.storyGuideEntries(navigator: Navigator) {
    entry<Route.StoryGuide> { key ->
        StoryGuideRoute(
            onGuideClick = { guideId -> navigator.navigateTo(Route.StoryGuideDetail(guideId)) },
            onBackClick = { navigator.goBack(key) },
        )
    }
    entry<Route.StoryGuideDetail> { key ->
        StoryGuideDetailRoute(
            guideId = key.guideId,
            onBackClick = { navigator.goBack(key) },
        )
    }
}
