package com.example.profilediscovery.common

import android.content.Context
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import androidx.core.content.edit

class SessionManager(context: Context) {
    private val sharedPrefs = context.getSharedPreferences("AppPreferences", Context.MODE_PRIVATE)
    companion object {
        private const val KEY_DARK_MODE = "dark_mode"
        private const val KEY_USER_ID = "user_id"
    }
    private val _isDarkModeEnabled = MutableStateFlow(sharedPrefs.getBoolean(KEY_DARK_MODE, false))
    val isDarkModeEnabled: StateFlow<Boolean> = _isDarkModeEnabled.asStateFlow()
    fun setDarkMode(enabled: Boolean) {
        sharedPrefs.edit().putBoolean(KEY_DARK_MODE, enabled).apply()
        _isDarkModeEnabled.value = enabled
    }
    fun saveUserId(userId: Long) {
        sharedPrefs.edit { putLong(KEY_USER_ID, userId) }
    }

    fun getUserId(): Long {
        return sharedPrefs.getLong(KEY_USER_ID, -1L)
    }

    fun clearSession() {
        sharedPrefs.edit().clear().apply()
        _isDarkModeEnabled.value = false
    }

    fun isUserLoggedIn(): Boolean {
        return getUserId() != -1L
    }
}