package com.myproject

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class MyProjectApplication : Application() {
    override fun onCreate() {
        super.onCreate()
    }
}