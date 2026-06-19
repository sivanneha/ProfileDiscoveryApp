package com.example.profilediscovery.data.repository

import android.content.Context
import android.net.Uri
import com.example.profilediscovery.data.local.dao.ProfileDao
import com.example.profilediscovery.data.local.entity.ProfileEntity
import com.example.profilediscovery.common.Resource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream

class ProfileRepository(
    private val profileDao: ProfileDao,
    private val context: Context
) {
    fun observeProfile(userId: Long): Flow<ProfileEntity?> = profileDao.observeProfile(userId)

    suspend fun saveProfile(profile: ProfileEntity): Resource<Unit> {
        return try {
            val permanentUri = saveImageLocally(profile.profileImageUri, profile.userId)
            profileDao.upsert(profile.copy(profileImageUri = permanentUri))
            Resource.Success(Unit)
        } catch (e: Exception) {
            Resource.Error(e.localizedMessage ?: "Could not save profile. Please try again.")
        }
    }

    private suspend fun saveImageLocally(uriString: String?, userId: Long): String? {
        if (uriString == null || !uriString.startsWith("content://")) return uriString

        return withContext(Dispatchers.IO) {
            try {
                val uri = Uri.parse(uriString)
                val inputStream = context.contentResolver.openInputStream(uri)
                val file = File(context.filesDir, "profile_$userId.jpg")
                val outputStream = FileOutputStream(file)
                inputStream?.use { input ->
                    outputStream.use { output ->
                        input.copyTo(output)
                    }
                }
                Uri.fromFile(file).toString()
            } catch (e: Exception) {
                uriString
            }
        }
    }
}
