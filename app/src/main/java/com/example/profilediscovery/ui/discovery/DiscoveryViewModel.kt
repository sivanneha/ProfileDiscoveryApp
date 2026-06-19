package com.example.profilediscovery.ui.discovery

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.profilediscovery.data.model.DiscoverProfile
import com.example.profilediscovery.data.repository.DiscoveryRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class DiscoveryUiState(
    val profiles: List<DiscoverProfile> = emptyList(),
    val searchQuery: String = "",
    val selectedLocation: String = "All"
)

class DiscoveryViewModel(
    private val repository: DiscoveryRepository,
    private val userId: Long
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    private val _selectedLocation = MutableStateFlow("All")
    val selectedLocation: StateFlow<String> = _selectedLocation

    init {
        viewModelScope.launch {
            repository.setupData()
        }
    }

    val locations: StateFlow<List<String>> = repository.getProfiles(userId)
        .map { profiles -> listOf("All") + profiles.map { it.location }.distinct() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), listOf("All"))

    val uiState: StateFlow<DiscoveryUiState> = combine(
        repository.getProfiles(userId),
        _searchQuery,
        _selectedLocation
    ) { profiles, query, location ->
        val filteredProfiles = profiles.filter { profile ->
            (profile.name.contains(query, ignoreCase = true) || profile.occupation.contains(query, ignoreCase = true)) &&
            (location == "All" || profile.location == location)
        }
        DiscoveryUiState(filteredProfiles, query, location)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), DiscoveryUiState())

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    fun onLocationChange(location: String) {
        _selectedLocation.value = location
    }

    fun toggleFavorite(profile: DiscoverProfile) {
        viewModelScope.launch {
            repository.toggleFavorite(profile)
        }
    }

    fun getProfile(profileId: String): StateFlow<DiscoverProfile?> {
        return repository.getProfileById(profileId, userId)
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)
    }

    class Factory(
        private val repository: DiscoveryRepository,
        private val userId: Long
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return DiscoveryViewModel(repository, userId) as T
        }
    }
}
