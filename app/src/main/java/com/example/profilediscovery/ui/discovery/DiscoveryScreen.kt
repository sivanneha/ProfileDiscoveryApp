package com.example.profilediscovery.ui.discovery

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.profilediscovery.data.model.DiscoverProfile
import com.example.profilediscovery.ui.components.ProfileImage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DiscoveryScreen(
    viewModel: DiscoveryViewModel,
    onProfileClick: (String) -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val locations by viewModel.locations.collectAsState()

    Scaffold(
        topBar = {
            Column {
                TopAppBar(title = { Text("Discover Profiles") })
                SearchBar(
                    query = uiState.searchQuery,
                    onQueryChange = viewModel::onSearchQueryChange,
                    onSearch = {},
                    active = false,
                    onActiveChange = {},
                    placeholder = { Text("Search by name or occupation") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                ) {}
                
                ScrollableTabRow(
                    selectedTabIndex = locations.indexOf(uiState.selectedLocation).coerceAtLeast(0),
                    edgePadding = 16.dp,
                    divider = {},
                    indicator = {}
                ) {
                    locations.forEach { location ->
                        FilterChip(
                            selected = uiState.selectedLocation == location,
                            onClick = { viewModel.onLocationChange(location) },
                            label = { Text(location) },
                            modifier = Modifier.padding(horizontal = 4.dp)
                        )
                    }
                }
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(uiState.profiles) { profile ->
                ProfileCard(
                    profile = profile,
                    onClick = { onProfileClick(profile.id) },
                    onFavoriteClick = { viewModel.toggleFavorite(profile) }
                )
            }
        }
    }
}

@Composable
fun ProfileCard(
    profile: DiscoverProfile,
    onClick: () -> Unit,
    onFavoriteClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            ProfileImage(
                imageUrl = profile.imageUrl,
                size = 80.dp,
                modifier = Modifier.padding(end = 16.dp)
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(text = profile.name, style = MaterialTheme.typography.titleLarge)
                Text(text = "${profile.occupation} • ${profile.age}", style = MaterialTheme.typography.bodyMedium)
                Text(text = profile.location, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
            }
            IconButton(onClick = onFavoriteClick) {
                Icon(
                    imageVector = if (profile.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = null,
                    tint = if (profile.isFavorite) Color.Red else Color.Gray
                )
            }
        }
    }
}
