package com.aepisode.app.core.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import com.aepisode.app.core.datastore.di.TokenPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import timber.log.Timber
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

// TODO: 토큰 암호화 적용 (DataStore + Tink)
/** 로그인 토큰을 기기에 저장하고 관리합니다. */
@Singleton
class TokenDataStore @Inject constructor(
    @TokenPreferences private val dataStore: DataStore<Preferences>,
) {
    private val tokenPreferences: Flow<Preferences> = dataStore.data.catch { exception ->
        if (exception is IOException) {
            Timber.e(exception, "토큰을 읽지 못했습니다.")
            emit(emptyPreferences())
        } else {
            throw exception
        }
    }

    val accessToken: Flow<String?> = tokenPreferences.map { preferences -> preferences[ACCESS_TOKEN] }

    val refreshToken: Flow<String?> = tokenPreferences.map { preferences -> preferences[REFRESH_TOKEN] }

    /** 로그인이나 토큰 재발급에 성공했을 때 호출합니다. */
    suspend fun saveTokens(
        accessToken: String,
        refreshToken: String,
    ) {
        dataStore.edit { preferences ->
            preferences[ACCESS_TOKEN] = accessToken
            preferences[REFRESH_TOKEN] = refreshToken
        }
    }

    /** 로그아웃이나 회원 탈퇴에 성공했을 때 호출합니다. */
    suspend fun clearTokens() {
        dataStore.edit { preferences ->
            preferences.remove(ACCESS_TOKEN)
            preferences.remove(REFRESH_TOKEN)
        }
    }

    private companion object {
        val ACCESS_TOKEN = stringPreferencesKey("access_token")
        val REFRESH_TOKEN = stringPreferencesKey("refresh_token")
    }
}
