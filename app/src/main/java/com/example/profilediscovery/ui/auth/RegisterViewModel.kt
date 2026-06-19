package com.example.profilediscovery.ui.auth

import androidx.lifecycle.ViewModel

class RegisterViewModel : ViewModel() {

    fun validateAndRegister(
        email: String,
        pass: String,
        confirmPass: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            onError("Enter a valid email address")
            return
        }
        if (pass.length < 6) {
            onError("Password must be at least 6 characters")
            return
        }
        if (pass != confirmPass) {
            onError("Passwords do not match")
            return
        }
        onSuccess()
    }
}