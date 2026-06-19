package com.example.profilediscovery.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.profilediscovery.data.local.entity.ProfileEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ProfileDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(profile: ProfileEntity): Long

    @Query("SELECT * FROM own_profile WHERE userId = :userId LIMIT 1")
    fun observeProfile(userId: Long): Flow<ProfileEntity?>

}