package com.example.profilediscovery.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.profilediscovery.data.local.dao.DiscoverProfileDao
import com.example.profilediscovery.data.local.dao.ProfileDao
import com.example.profilediscovery.data.local.entity.DiscoverProfileEntity
import com.example.profilediscovery.data.local.entity.ProfileEntity

@Database(
    entities = [
        ProfileEntity::class,
        DiscoverProfileEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun profileDao(): ProfileDao
    abstract fun discoverProfileDao(): DiscoverProfileDao

    companion object {
        const val DATABASE_NAME = "profile_discovery.db"
    }
}
