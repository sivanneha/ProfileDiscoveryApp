package com.example.profilediscovery.ui.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.profilediscovery.common.Resource
import com.example.profilediscovery.common.Validators
import com.example.profilediscovery.data.local.entity.ProfileEntity
import com.example.profilediscovery.data.repository.ProfileRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ProfileFormState(
    val fullName: String = "",
    val age: String = "",
    val email: String = "",
    val phoneNumber: String = "",
    val occupation: String = "",
    val location: String = "",
    val aboutMe: String = "",
    val profileImageUri: String? = null,
    val fullNameError: String? = null,
    val ageError: String? = null,
    val emailError: String? = null,
    val phoneError: String? = null,
    val isLoading: Boolean = false,
    val isSaving: Boolean = false,
    val hasExistingProfile: Boolean = false,
    val errorMessage: String? = null,
    val saveSuccess: Boolean = false
)

class ProfileViewModel(
    private val profileRepository: ProfileRepository,
    private val userId: Long
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileFormState())
    val uiState: StateFlow<ProfileFormState> = _uiState.asStateFlow()

    init {
        observeProfile()
    }

    private fun observeProfile() {
        if (userId == -1L) return
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            profileRepository.observeProfile(userId).collect { existing ->
                if (existing != null) {
                    _uiState.update { currentState ->
                        currentState.copy(
                            fullName = currentState.fullName.ifBlank { existing.fullName },
                            age = currentState.age.ifBlank { existing.age.toString() },
                            email = currentState.email.ifBlank { existing.email },
                            phoneNumber = currentState.phoneNumber.ifBlank { existing.phoneNumber },
                            occupation = currentState.occupation.ifBlank { existing.occupation },
                            location = currentState.location.ifBlank { existing.location },
                            aboutMe = currentState.aboutMe.ifBlank { existing.aboutMe },
                            profileImageUri = currentState.profileImageUri ?: existing.profileImageUri,
                            hasExistingProfile = true,
                            isLoading = false
                        )
                    }
                } else {
                    _uiState.update { it.copy(isLoading = false) }
                }
            }
        }
    }

    fun onFullNameChange(v: String) = _uiState.update { it.copy(fullName = v, fullNameError = null) }
    fun onAgeChange(v: String) = _uiState.update { it.copy(age = v, ageError = null) }
    fun onEmailChange(v: String) = _uiState.update { it.copy(email = v, emailError = null) }
    fun onPhoneChange(v: String) = _uiState.update { it.copy(phoneNumber = v, phoneError = null) }
    fun onOccupationChange(v: String) = _uiState.update { it.copy(occupation = v) }
    fun onLocationChange(v: String) = _uiState.update { it.copy(location = v) }
    fun onAboutMeChange(v: String) = _uiState.update { it.copy(aboutMe = v) }
    fun onProfileImageSelected(uri: String) = _uiState.update { it.copy(profileImageUri = uri) }

    fun saveProfile() {
        val s = _uiState.value
        val fullNameError = if (!Validators.isValidName(s.fullName)) "Enter your full name" else null
        val ageError = if (!Validators.isValidAge(s.age)) "Enter a valid age" else null
        val emailError = if (!Validators.isValidEmail(s.email)) "Enter a valid email address" else null
        val phoneError = if (!Validators.isValidPhone(s.phoneNumber)) "Enter a valid phone number" else null

        if (fullNameError != null || ageError != null || emailError != null || phoneError != null) {
            _uiState.update {
                it.copy(
                    fullNameError = fullNameError,
                    ageError = ageError,
                    emailError = emailError,
                    phoneError = phoneError
                )
            }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true, errorMessage = null) }
            val entity = ProfileEntity(
                userId = userId,
                fullName = s.fullName.trim(),
                age = s.age.toInt(),
                email = s.email.trim(),
                phoneNumber = s.phoneNumber.trim(),
                occupation = s.occupation.trim(),
                location = s.location.trim(),
                aboutMe = s.aboutMe.trim(),
                profileImageUri = s.profileImageUri
            )
            when (val result = profileRepository.saveProfile(entity)) {
                is Resource.Success -> _uiState.update { it.copy(isSaving = false, saveSuccess = true, hasExistingProfile = true) }
                is Resource.Error -> _uiState.update { it.copy(isSaving = false, errorMessage = result.message) }
                Resource.Loading -> Unit
            }
        }
    }

    fun consumeSaveSuccess() = _uiState.update { it.copy(saveSuccess = false) }

    class Factory(
        private val repository: ProfileRepository,
        private val userId: Long
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return ProfileViewModel(repository, userId) as T
        }
    }
}
