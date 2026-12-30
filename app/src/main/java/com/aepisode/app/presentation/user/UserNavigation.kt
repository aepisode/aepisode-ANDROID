package com.aepisode.app.presentation.user

import androidx.navigation3.runtime.EntryProviderScope
import com.aepisode.app.core.navigation.Navigator
import com.aepisode.app.core.navigation.Route
import com.aepisode.app.presentation.user.account.AccountRoute
import com.aepisode.app.presentation.user.childinfo.ChildInfoRoute
import com.aepisode.app.presentation.user.mypage.MyPageRoute
import com.aepisode.app.presentation.user.setting.LogoutRoute
import com.aepisode.app.presentation.user.setting.SettingRoute
import com.aepisode.app.presentation.user.starhistory.StarHistoryRoute
import com.aepisode.app.presentation.user.terms.TermsRoute
import com.aepisode.app.presentation.user.withdrawal.WithdrawalRoute

/**
 * 마이페이지와 설정 하위 경로를 등록합니다. 로그아웃과 탈퇴 성공 시에만 인증 화면으로 초기화합니다.
 *
 * @param navigator 메인 화면의 이동 상태를 공유하는 처리기입니다.
 */
internal fun EntryProviderScope<Route>.userEntries(navigator: Navigator) {
    entry<Route.MyPage> {
        MyPageRoute(
            onAccountClick = { navigator.navigateTo(Route.Account) },
            onChildInfoClick = { navigator.navigateTo(Route.ChildInfo) },
            onStarHistoryClick = { navigator.navigateTo(Route.StarHistory) },
            onStoryGuideClick = { navigator.navigateTo(Route.StoryGuide) },
            onSettingClick = { navigator.navigateTo(Route.Setting) },
        )
    }
    entry<Route.Account> { key ->
        AccountRoute(
            onBackClick = { navigator.goBack(key) },
        )
    }
    entry<Route.ChildInfo> { key ->
        ChildInfoRoute(
            onBackClick = { navigator.goBack(key) },
        )
    }
    entry<Route.StarHistory> { key ->
        StarHistoryRoute(
            onBackClick = { navigator.goBack(key) },
        )
    }
    entry<Route.Setting> { key ->
        SettingRoute(
            onTermsClick = { navigator.navigateTo(Route.Terms) },
            onLogoutClick = { navigator.navigateTo(Route.Logout) },
            onWithdrawalClick = { navigator.navigateTo(Route.Withdrawal) },
            onBackClick = { navigator.goBack(key) },
        )
    }
    entry<Route.Terms> { key ->
        TermsRoute(
            onBackClick = { navigator.goBack(key) },
        )
    }
    entry<Route.Logout> { key ->
        LogoutRoute(
            onLogoutComplete = navigator::returnToLogin,
            onBackClick = { navigator.goBack(key) },
        )
    }
    entry<Route.Withdrawal> { key ->
        WithdrawalRoute(
            onWithdrawalComplete = navigator::returnToLogin,
            onBackClick = { navigator.goBack(key) },
        )
    }
}
