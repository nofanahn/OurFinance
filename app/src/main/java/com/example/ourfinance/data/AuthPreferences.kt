package com.example.ourfinance.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.map
import androidx.datastore.preferences.core.edit

val Context.dataStore by preferencesDataStore("auth_pref")

class AuthPreferences(private val context: Context) {

    companion object {
        val KEY_NAME = stringPreferencesKey("name")
        val KEY_ROLE = stringPreferencesKey("role")
        val KEY_LOGGED_IN = booleanPreferencesKey("logged_in")
    }

    val authFlow = context.dataStore.data.map { pref ->
        val name = pref[KEY_NAME] ?: ""
        val role = pref[KEY_ROLE] ?: ""
        val loggedIn = pref[KEY_LOGGED_IN] ?: false
        Triple(name, role, loggedIn)
    }

    suspend fun saveAuth(name: String, role: String) {
        context.dataStore.edit { pref ->
            pref[KEY_NAME] = name
            pref[KEY_ROLE] = role
            pref[KEY_LOGGED_IN] = true
        }
    }

    suspend fun logout() {
        context.dataStore.edit { pref ->
            pref[KEY_LOGGED_IN] = false
        }
    }
}
