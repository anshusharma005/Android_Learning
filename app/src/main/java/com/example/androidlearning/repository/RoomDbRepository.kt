package com.example.androidlearning.repository

import com.example.androidlearning.room_db.UserInfoDao
import com.example.androidlearning.room_db.UserInfoEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import javax.inject.Inject

class RoomDbRepository @Inject constructor(
    private val userInfoDao: UserInfoDao
) {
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