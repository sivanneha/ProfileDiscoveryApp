package com.example.profilediscovery.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "own_profile")
data class ProfileEntity(
    @PrimaryKey
    val userId: Long,
    val fullName: String,
    val age: Int,
    val email: String,
    val phoneNumber: String,
    val occupation: String,
    val location: String,
    val aboutMe: String,
    val profileImageUri: String? = null
)
