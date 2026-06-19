package com.example.profilediscovery.ui.auth

import androidx.lifecycle.ViewModel


class LoginViewModel : ViewModel() {

    fun validateAndLogin(
        email: String,
        password: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            onError("Enter a valid email address")
            return
        }

        if (password.isBlank()) {
            onError("Password is required")
            return
        }

        if (email.isNotEmpty() && password.isNotEmpty()) {
            onSuccess()
        } else {
            onError("Invalid credentials")
        }
    }
}