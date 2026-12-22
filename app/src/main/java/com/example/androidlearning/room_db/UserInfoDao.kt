package com.example.androidlearning.room_db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface UserInfoDao {

    @Insert
    suspend fun insertUserInfo(userInfoEntity: UserInfoEntity)

    @Delete
    suspend fun deleteUserInfo(userInfoEntity: UserInfoEntity)

    @Query("SELECT * FROM userInfo ORDER BY id DESC")
    fun getAllUserInfo(): Flow<List<UserInfoEntity>>

//    @Query("SELECT * FROM userInfo ORDER BY id DESC")
//    suspend fun getAllUserInfo(): List<UserInfoEntity>

    //Updates the whole row by id
    @Update
    suspend fun updateUserInfo(userInfoEntity: UserInfoEntity): Int

    //Update specific columns only
    @Query("UPDATE userInfo SET userName = :userName, passWord = :passWord WHERE id = :id")
    suspend fun updateUserById(id: Int, userName: String, passWord: String): Int

    @Upsert
    suspend fun upsertUserInfo(userInfoEntity: UserInfoEntity)

}