package com.aepisode.app.presentation.main

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberDecoratedNavEntries
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.aepisode.app.BuildConfig
import com.aepisode.app.core.navigation.NavigationState
import com.aepisode.app.core.navigation.Navigator
import com.aepisode.app.core.navigation.Route
import com.aepisode.app.presentation.auth.LoginRoute
import com.aepisode.app.presentation.auth.SplashRoute
import com.aepisode.app.presentation.home.HomeRoute
import com.aepisode.app.presentation.story.storycollection.StoryCollectionRoute
import com.aepisode.app.presentation.story.storycreation.StoryCreationRoute
import com.aepisode.app.presentation.user.mypage.MyPageRoute

/**
 * 인증 흐름 또는 현재 선택된 탭의 화면을 표시합니다.
 *
 * 상세 화면의 뒤로가기는 NavDisplay가 처리합니다. 동화 모음과 마이페이지의 시작 화면에서는
 * 홈 탭으로 돌아가고, 홈과 인증 시작 화면에서는 시스템에 처리를 맡깁니다.
 *
 * @param state 탭별 이동 기록을 보관하는 상태입니다.
 * @param navigator [state]에 연결된 화면 이동 처리기입니다.
 * @param modifier 공통 여백을 포함한 화면 영역입니다.
 */
@Composable
internal fun MainNavDisplay(
    state: NavigationState,
    navigator: Navigator,
    modifier: Modifier = Modifier,
) {
    val provider = remember(navigator) { mainEntryProvider(navigator) }
    val entries =
        when (val tab = state.currentTab) {
            null -> rememberStackEntries(state.backStack, provider)
            else -> {
                val home = rememberStackEntries(state.home, provider)
                val collection = rememberStackEntries(state.collection, provider)
                val myPage = rememberStackEntries(state.myPage, provider)
                when (tab) {
                    Route.Home -> home
                    Route.StoryCollection -> collection
                    Route.MyPage -> myPage
                }
            }
        }

    BackHandler(enabled = state.currentRoute == Route.StoryCollection || state.currentRoute == Route.MyPage) {
        navigator.goBack()
    }
    NavDisplay(
        entries = entries,
        modifier = modifier,
        onBack = { navigator.goBack() },
    )
}

/**
 * 탭마다 별도의 저장 상태와 ViewModel 저장소를 유지합니다.
 * 탭 전환 시에도 비활성 탭의 호출을 유지해야 해당 화면의 상태가 보존됩니다.
 */
@Composable
private fun rememberStackEntries(
    stack: List<Route>,
    provider: (Route) -> NavEntry<Route>,
): List<NavEntry<Route>> =
    rememberDecoratedNavEntries(
        backStack = stack,
        entryDecorators =
            listOf(
                rememberSaveableStateHolderNavEntryDecorator(),
                rememberViewModelStoreNavEntryDecorator(),
            ),
        entryProvider = provider,
    )

private fun mainEntryProvider(navigator: Navigator) =
    entryProvider<Route> {
        entry<Route.Splash> {
            SplashRoute()
            LaunchedEffect(Unit) { navigator.finishSplash(isSignedIn = false) }
        }
        entry<Route.Login> {
            Box(Modifier.fillMaxSize()) {
                LoginRoute()
                if (BuildConfig.DEBUG) {
                    Button(
                        onClick = navigator::enterMain,
                        modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 32.dp),
                    ) {
                        Text("테스트용 홈 진입")
                    }
                }
            }
        }
        entry<Route.Home> { HomeRoute() }
        entry<Route.StoryCollection> { StoryCollectionRoute() }
        entry<Route.MyPage> { MyPageRoute() }
        entry<Route.StoryCreation> { StoryCreationRoute() }
    }
