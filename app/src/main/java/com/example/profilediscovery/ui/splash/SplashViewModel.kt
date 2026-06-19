package com.example.profilediscovery.ui.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SplashViewModel : ViewModel() {

    fun checkSessionWithDelay(onSessionResolved: () -> Unit) {
        viewModelScope.launch {
            delay(1500) // 1.5 seconds
            onSessionResolved()
        }
    }
}