package com.example.androidlearning.room_db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [UserInfoEntity::class], version = 1, exportSchema = false)
abstract class UserInfoRoomDb : RoomDatabase() {

    abstract fun userInfoDao(): UserInfoDao

    companion object {
        @Volatile
        private var INSTANCE: UserInfoRoomDb? = null

        fun getInstance(context: Context): UserInfoRoomDb {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext, UserInfoRoomDb::class.java, "android_learning.db"
                ).build().also {
                    INSTANCE = it
                }
            }
        }
    }

}