package com.example.sekai

import android.app.Application
import com.example.sekai.di.AppContainer

class SekaiApplication : Application() {

    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
