package com.example.androidlearning.application

import android.app.Application
import com.example.androidlearning.dagger.AppComponent
import com.example.androidlearning.dagger.DaggerAppComponent

class AndroidLearningApp : Application() {
    lateinit var appComponent: AppComponent
        private set

    override fun onCreate() {
        super.onCreate()
        appComponent = DaggerAppComponent.factory().create(this)
    }
}