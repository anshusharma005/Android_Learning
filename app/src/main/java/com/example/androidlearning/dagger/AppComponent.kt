package com.example.androidlearning.dagger

import android.content.Context
import com.example.androidlearning.activities.PostsComposeActivity
import com.example.androidlearning.activities.RoomActivity
import dagger.BindsInstance
import dagger.Component
import javax.inject.Singleton

@Singleton
@Component(modules = [DatabaseModule::class, NetworkModule::class])
interface AppComponent {

    fun inject(activity: RoomActivity)
    fun inject(activity: PostsComposeActivity)

    @Component.Factory
    interface Factory {
        fun create(@BindsInstance context: Context): AppComponent
    }
}