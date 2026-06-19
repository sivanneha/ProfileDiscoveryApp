package com.example.profilediscovery.ui.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.profilediscovery.common.SessionManager

class SettingsViewModel(private val sessionManager: SessionManager) : ViewModel() {

    val isDarkModeEnabled = sessionManager.isDarkModeEnabled

    fun toggleDarkMode(enabled: Boolean) {
        sessionManager.setDarkMode(enabled)
    }

    fun logout() {
        sessionManager.clearSession()
    }

    class Factory(private val sessionManager: SessionManager) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return SettingsViewModel(sessionManager) as T
        }
    }
}
