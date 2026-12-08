package com.playground.android

import android.app.Application
import com.playground.android.di.AppContainer

class ShopApplication : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
