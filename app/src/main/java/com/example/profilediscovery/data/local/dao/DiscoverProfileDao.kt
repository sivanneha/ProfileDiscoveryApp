package com.example.profilediscovery.data.local.dao

import androidx.room.*
import com.example.profilediscovery.data.local.entity.DiscoverProfileEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface DiscoverProfileDao {
    @Query("SELECT * FROM discovery_profiles")
    fun getAllProfiles(): Flow<List<DiscoverProfileEntity>>

    @Query("SELECT * FROM discovery_profiles WHERE id = :id")
    fun getProfileById(id: String): Flow<DiscoverProfileEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(profiles: List<DiscoverProfileEntity>): List<Long>

    @Query("UPDATE discovery_profiles SET isFavorite = :isFavorite WHERE id = :id")
    suspend fun updateFavoriteStatus(id: String, isFavorite: Boolean): Int

    @Query("SELECT COUNT(*) FROM discovery_profiles")
    suspend fun getCount(): Int
}
