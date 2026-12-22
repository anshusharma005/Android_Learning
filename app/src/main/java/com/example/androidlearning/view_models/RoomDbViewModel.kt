package com.example.androidlearning.view_models

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.androidlearning.repository.RoomDbRepository
import com.example.androidlearning.room_db.UserInfoEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class RoomDbViewModel(private val repository: RoomDbRepository) : ViewModel() {
    val userInfoStateflow: StateFlow<List<UserInfoEntity>> = repository.getAllUserInfo()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    fun insertUser(userInfoEntity: UserInfoEntity) {
        viewModelScope.launch {
            repository.insertUser(userInfoEntity)
        }
    }

    fun deleteUserInfo(userInfoEntity: UserInfoEntity) {
        viewModelScope.launch {
            repository.deleteUser(userInfoEntity)
        }
    }

    fun updateUser(userInfoEntity: UserInfoEntity) {
        viewModelScope.launch {
            val updatedRows = repository.updateUser(userInfoEntity)
            Log.d("RoomDbViewModel", "Updated rows: $updatedRows") // 0 if id wasn't found
        }
    }
}