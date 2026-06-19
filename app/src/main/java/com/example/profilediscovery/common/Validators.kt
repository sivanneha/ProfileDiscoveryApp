package com.example.profilediscovery.common

import android.util.Patterns

object Validators {

    fun isValidEmail(email: String): Boolean =
        email.isNotBlank() && Patterns.EMAIL_ADDRESS.matcher(email).matches()
    fun isValidPhone(phone: String): Boolean =
        phone.isBlank() || phone.length in 7..15
    fun isValidName(name: String): Boolean =
        name.isNotBlank() && name.length >= 2
    fun isValidAge(age: String): Boolean {
        val value = age.toIntOrNull() ?: return false
        return value in 1..120
    }
}
