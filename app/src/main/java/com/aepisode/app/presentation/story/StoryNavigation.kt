package com.aepisode.app.presentation.story

import androidx.navigation3.runtime.EntryProviderScope
import com.aepisode.app.core.navigation.Navigator
import com.aepisode.app.core.navigation.Route
import com.aepisode.app.presentation.story.storycollection.StoryCollectionRoute
import com.aepisode.app.presentation.story.storycreation.StoryCreationRoute
import com.aepisode.app.presentation.story.storyplayer.StoryPlayerRoute

/**
 * 동화 모음, 생성, 재생 경로를 등록합니다. 완료된 단계는 교체하고 취소 시에는 진입 화면으로 돌아갑니다.
 *
 * @param navigator 메인 화면의 이동 상태를 공유하는 처리기입니다.
 */
internal fun EntryProviderScope<Route>.storyEntries(navigator: Navigator) {
    entry<Route.StoryCollection> {
        StoryCollectionRoute(
            onStoryClick = { storyId -> navigator.navigateTo(Route.StoryPlayer(storyId)) },
        )
    }
    entry<Route.StoryCreation> { key ->
        StoryCreationRoute(
            onPlayStoryClick = { storyId -> navigator.replaceCurrent(key, Route.StoryPlayer(storyId)) },
            onCollectionClick = { navigator.finishToCollection(key) },
            onBackClick = { navigator.goBack(key) },
        )
    }
    entry<Route.StoryPlayer> { key ->
        StoryPlayerRoute(
            storyId = key.storyId,
            onGuideClick = { guideId -> navigator.replaceCurrent(key, Route.StoryGuideDetail(guideId)) },
            onCollectionClick = { navigator.finishToCollection(key) },
            onBackClick = { navigator.goBack(key) },
        )
    }
}
