package com.example.androidlearning.repository

import android.content.Context
import com.example.androidlearning.room_db.UserInfoDao
import com.example.androidlearning.room_db.UserInfoEntity
import com.example.androidlearning.room_db.UserInfoRoomDb
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class RoomDbRepository(context: Context) {
    private val userInfoDao: UserInfoDao = UserInfoRoomDb.getInstance(context).userInfoDao()

    suspend fun insertUser(userInfoEntity: UserInfoEntity) {
        withContext(Dispatchers.IO) {
            userInfoDao.insertUserInfo(userInfoEntity)
        }
    }

    suspend fun deleteUser(userInfoEntity: UserInfoEntity) {
        withContext(Dispatchers.IO) {
            userInfoDao.deleteUserInfo(userInfoEntity)
        }
    }

    fun getAllUserInfo(): Flow<List<UserInfoEntity>> {
        return userInfoDao.getAllUserInfo()
    }

    suspend fun updateUser(userInfoEntity: UserInfoEntity): Int {
        return userInfoDao.updateUserInfo(userInfoEntity)
    }

}