package com.example.school.sync

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("schoolgate-offline", "engine ready=$ok ($message)") }
    }
}
