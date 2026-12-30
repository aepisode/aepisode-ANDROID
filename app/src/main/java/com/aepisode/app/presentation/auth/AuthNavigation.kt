package com.aepisode.app.presentation.auth

import androidx.navigation3.runtime.EntryProviderScope
import com.aepisode.app.core.navigation.Navigator
import com.aepisode.app.core.navigation.Route
import com.aepisode.app.presentation.onboarding.OnboardingRoute
import com.aepisode.app.presentation.splash.SplashRoute

/**
 * 스플래시와 로그인, 신규 회원의 온보딩 경로를 등록합니다.
 *
 * @param navigator 메인 화면의 이동 상태를 공유하는 처리기입니다.
 */
internal fun EntryProviderScope<Route>.authEntries(navigator: Navigator) {
    entry<Route.Splash> {
        SplashRoute(
            onSessionChecked = navigator::finishSplash,
        )
    }
    entry<Route.Login> {
        LoginRoute(
            onLoginSuccess = navigator::enterMain,
            onSignUpRequired = navigator::openOnboarding,
        )
    }
    entry<Route.Onboarding> { key ->
        OnboardingRoute(
            onSignUpComplete = navigator::enterMain,
            onBackClick = { navigator.goBack(key) },
        )
    }
}
