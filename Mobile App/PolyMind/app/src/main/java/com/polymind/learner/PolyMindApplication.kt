package com.polymind.learner

import android.app.Application
import com.polymind.learner.data.AppContainer

class PolyMindApplication : Application() {

    lateinit var appContainer: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()

        appContainer = AppContainer(this)
    }
}