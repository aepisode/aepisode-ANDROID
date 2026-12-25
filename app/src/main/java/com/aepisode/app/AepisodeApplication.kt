package com.aepisode.app

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class AepisodeApplication : Application() {
    override fun onCreate() {
        super.onCreate()
    }
}
