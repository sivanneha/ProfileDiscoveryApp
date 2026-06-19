package com.example.profilediscovery.ui.auth

import androidx.lifecycle.ViewModel

class ForgotPasswordViewModel : ViewModel() {

    fun validateAndReset(
        email: String,
        newPassword: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            onError("Enter a valid email address")
            return
        }
        if (newPassword.length < 6) {
            onError("Password must be at least 6 characters")
            return
        }
        onSuccess()
    }
}