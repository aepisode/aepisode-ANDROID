package com.aepisode.app.core.datastore.di

import javax.inject.Qualifier

/** 토큰을 저장하는 DataStore를 구분합니다. */
@Qualifier
@Target(AnnotationTarget.FUNCTION, AnnotationTarget.VALUE_PARAMETER)
@Retention(AnnotationRetention.BINARY)
annotation class TokenPreferences
