package com.aepisode.app.presentation.main

import androidx.annotation.DrawableRes
import com.aepisode.app.R
import com.aepisode.app.core.navigation.Route

/**
 * 하단 바의 표시 순서와 탭별 동화 만들기 버튼 노출 정책을 정의합니다.
 *
 * @property route 탭의 시작 화면입니다. 상세 화면에서는 [from]이 null을 반환합니다.
 * @property title 탭의 표시 이름이자 접근성 레이블입니다.
 * @property iconRes 탭 아이콘의 drawable 리소스입니다.
 * @property showFab 시작 화면에서 동화 만들기 버튼을 표시할지 결정합니다.
 */
internal enum class MainTab(
    val route: Route.Tab,
    val title: String,
    @field:DrawableRes val iconRes: Int,
    val showFab: Boolean,
) {
    HOME(Route.Home, "홈", R.drawable.ic_main_home, true),
    STORY_COLLECTION(Route.StoryCollection, "동화 모음", R.drawable.ic_main_collection, true),
    MY_PAGE(Route.MyPage, "마이페이지", R.drawable.ic_main_profile, false),
    ;

    companion object {
        fun from(route: Route): MainTab? = entries.firstOrNull { it.route == route }
    }
}
