package com.example.androidlearning.utils

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.core.IOException
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_prefs")

class UserPreferences(context: Context) {
    private val appContext = context.applicationContext

    companion object {
        val USER_NAME = stringPreferencesKey("user_name")
    }

    private val getDataPreference: Flow<Preferences> = appContext.dataStore.data.catch { e ->
        if (e is IOException) emit(emptyPreferences()) else throw e
    }

    val userName = getDataPreference.map { prefs -> prefs[USER_NAME] ?: "Guest" }

    suspend fun saveUserName(name: String) {
        appContext.dataStore.edit { prefs ->
            prefs[USER_NAME] = name
        }
    }
}