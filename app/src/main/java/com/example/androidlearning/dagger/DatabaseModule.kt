package com.example.androidlearning.dagger

import android.content.Context
import androidx.room.Room
import com.example.androidlearning.room_db.UserInfoDao
import com.example.androidlearning.room_db.UserInfoRoomDb
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
class DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(context: Context): UserInfoRoomDb {
        return Room.databaseBuilder(
            context.applicationContext,
            UserInfoRoomDb::class.java,
            "android_learning.db"
        ).build()
    }

    @Provides
    fun provideUserInfoDao(db: UserInfoRoomDb): UserInfoDao {
        return db.userInfoDao()
    }
}