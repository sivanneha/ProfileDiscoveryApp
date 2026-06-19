package com.example.profilediscovery.data.model

data class DiscoverProfile(
    val id: String,
    val name: String,
    val age: Int,
    val occupation: String,
    val location: String,
    val bio: String,
    val imageUrl: String,
    val email: String,
    val phoneNumber: String,
    val isFavorite: Boolean = false
)
