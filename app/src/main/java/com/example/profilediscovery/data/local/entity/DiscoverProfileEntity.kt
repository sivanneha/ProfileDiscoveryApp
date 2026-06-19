package com.example.profilediscovery.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "discovery_profiles")
data class DiscoverProfileEntity(
    @PrimaryKey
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
