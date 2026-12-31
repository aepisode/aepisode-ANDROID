package com.aepisode.app.core.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

/**
 * 화면과 이동 인자를 함께 저장하는 Navigation 3 키입니다.
 *
 * 인증 화면은 루트에서 관리합니다. 메인 화면을 추가할 때는 이동 방식에 따라
 * [Tab] 또는 [Detail]을 구현하고 상태 복원을 위해 `@Serializable`을 붙입니다.
 */
@Serializable
sealed interface Route : NavKey {
    /** 독립적인 이동 기록을 갖는 하단 탭입니다. [Navigator.selectTab]으로 전환합니다. */
    @Serializable
    sealed interface Tab : Route

    /** 현재 탭의 이동 기록에 추가할 화면입니다. [Navigator.navigateTo]로 엽니다. */
    @Serializable
    sealed interface Detail : Route

    /** 앱 시작 시 인증 상태를 확인하는 동안에만 표시합니다. */
    @Serializable
    data object Splash : Route

    @Serializable
    data object Login : Route

    @Serializable
    data object Onboarding : Route

    @Serializable
    data object Home : Tab

    @Serializable
    data object StoryCollection : Tab

    @Serializable
    data object MyPage : Tab

    @Serializable
    data object StoryCreation : Detail

    /**
     * 동화 재생 화면으로 이동하기 위한 Route입니다.
     *
     * 동화 생성 완료 화면 또는 동화 모음 화면에서 진입할 수 있습니다.
     *
     * @property storyId 재생할 동화의 고유 식별자입니다.
     */
    @Serializable
    data class StoryPlayer(
        val storyId: String,
    ) : Detail

    @Serializable
    data object StoryGuide : Detail

    /**
     * 재생 종료 후 또는 대화 가이드 목록에서 여는 상세 화면입니다.
     *
     * @property guideId 선택한 대화 가이드의 식별자입니다.
     */
    @Serializable
    data class StoryGuideDetail(
        val guideId: String,
    ) : Detail

    @Serializable
    data object Account : Detail

    @Serializable
    data object ChildInfo : Detail

    @Serializable
    data object StarHistory : Detail

    @Serializable
    data object Setting : Detail

    @Serializable
    data object Terms : Detail

    /** 로그아웃 확인 화면입니다. 로그아웃이 완료된 후에만 [Navigator.returnToLogin]을 호출합니다. */
    @Serializable
    data object Logout : Detail

    @Serializable
    data object Withdrawal : Detail
}
