package com.example.profilediscovery.data.repository

import com.example.profilediscovery.data.local.dao.DiscoverProfileDao
import com.example.profilediscovery.data.local.dao.ProfileDao
import com.example.profilediscovery.data.local.entity.DiscoverProfileEntity
import com.example.profilediscovery.data.model.DiscoverProfile
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine

class DiscoveryRepository(
    private val discoverProfileDao: DiscoverProfileDao,
    private val profileDao: ProfileDao
) {

    fun getProfiles(currentUserId: Long): Flow<List<DiscoverProfile>> {
        return combine(
            discoverProfileDao.getAllProfiles(),
            profileDao.observeProfile(currentUserId)
        ) { discoveryEntities, ownProfile ->
            val displayList = discoveryEntities.map { it.toDomain() }.toMutableList()
            if (ownProfile != null) {
                val savedFavoriteStatus = discoveryEntities.find { it.id == currentUserId.toString() }?.isFavorite ?: false

                val myProfile = DiscoverProfile(
                    id = currentUserId.toString(), 
                    name = ownProfile.fullName,
                    age = ownProfile.age,
                    occupation = ownProfile.occupation,
                    location = ownProfile.location,
                    bio = ownProfile.aboutMe,
                    imageUrl = ownProfile.profileImageUri ?: "profile1",
                    email = ownProfile.email,
                    phoneNumber = ownProfile.phoneNumber,
                    isFavorite = savedFavoriteStatus
                )

                displayList.removeAll { it.id == currentUserId.toString() }
                displayList.add(0, myProfile)
            }
            
            displayList
        }
    }
    fun getProfileById(id: String, currentUserId: Long): Flow<DiscoverProfile?> {
        return combine(
            discoverProfileDao.getProfileById(id),
            profileDao.observeProfile(currentUserId)
        ) { entity, ownProfile ->
            if (id == currentUserId.toString() && ownProfile != null) {
                val savedFavoriteStatus = entity?.isFavorite ?: false
                
                DiscoverProfile(
                    id = id,
                    name = ownProfile.fullName,
                    age = ownProfile.age,
                    occupation = ownProfile.occupation,
                    location = ownProfile.location,
                    bio = ownProfile.aboutMe,
                    imageUrl = ownProfile.profileImageUri ?: (entity?.imageUrl ?: "profile1"),
                    email = ownProfile.email,
                    phoneNumber = ownProfile.phoneNumber,
                    isFavorite = savedFavoriteStatus
                )
            } else {
                entity?.toDomain()
            }
        }
    }
    suspend fun toggleFavorite(profile: DiscoverProfile) {
        val newState = !profile.isFavorite
        val updatedRows = discoverProfileDao.updateFavoriteStatus(profile.id, newState)
        
        if (updatedRows == 0) {
            val entity = DiscoverProfileEntity(
                id = profile.id,
                name = profile.name,
                age = profile.age,
                occupation = profile.occupation,
                location = profile.location,
                bio = profile.bio,
                imageUrl = profile.imageUrl,
                email = profile.email,
                phoneNumber = profile.phoneNumber,
                isFavorite = newState
            )
            discoverProfileDao.insertAll(listOf(entity))
        }
    }
    suspend fun setupData() {
        if (discoverProfileDao.getCount() == 0) {
            val initialProfiles = listOf(
                DiscoverProfileEntity("1", "Anand", 29, "Software Engineer", "Delhi", "Passionate about building apps.", "profile1", "anand@gmail.com", "+1234567890"),
                DiscoverProfileEntity("2", "Aparna", 31, "Graphic Designer", "Kolkata", "Photography.", "profile4", "aparna@gmail.com", "+442079460123"),
                DiscoverProfileEntity("3", "Ajit", 32, "Marketing Manager", "Bangalore", "Content writing.", "profile2", "ajit@gmail.com", "+919876543210"),
                DiscoverProfileEntity("4", "Rani", 28, "Scientist", "Chennai", "Research.", "profile5", "rani@gmail.com", "+4930123456"),
                DiscoverProfileEntity("5", "Vishnu", 30, "Product Manager", "Trivandrum", "Solo traveller.", "profile3", "vishnu@gmail.com", "+14165550123"),
                DiscoverProfileEntity("6", "Priya", 35, "Doctor", "Mumbai", "Yoga and Swimming.", "profile6", "priya@gmail.com", "+61298765432")
            )
            discoverProfileDao.insertAll(initialProfiles)
        }
    }
    private fun DiscoverProfileEntity.toDomain() = DiscoverProfile(
        id, name, age, occupation, location, bio, imageUrl, email, phoneNumber, isFavorite
    )
}
