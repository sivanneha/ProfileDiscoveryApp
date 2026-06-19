package com.example.profilediscovery.ui.favorites

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.profilediscovery.ui.discovery.DiscoveryViewModel
import com.example.profilediscovery.ui.discovery.ProfileCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoritesScreen(
    viewModel: DiscoveryViewModel,
    onProfileClick: (String) -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val favoriteProfiles = uiState.profiles.filter { it.isFavorite }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Saved Profiles") })
        }
    ) { padding ->
        if (favoriteProfiles.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No saved profiles yet.",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(favoriteProfiles) { profile ->
                    ProfileCard(
                        profile = profile,
                        onClick = { onProfileClick(profile.id) },
                        onFavoriteClick = { viewModel.toggleFavorite(profile) }
                    )
                }
            }
        }
    }
}
