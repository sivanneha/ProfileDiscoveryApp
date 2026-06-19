package com.example.profilediscovery.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FormatQuote
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.profilediscovery.common.SessionManager
import com.example.profilediscovery.data.repository.DiscoveryRepository
import com.example.profilediscovery.data.repository.ProfileRepository
import com.example.profilediscovery.data.repository.QuoteRepository
import com.example.profilediscovery.ui.auth.ForgotPasswordScreen
import com.example.profilediscovery.ui.auth.LoginScreen
import com.example.profilediscovery.ui.auth.RegisterScreen
import com.example.profilediscovery.ui.discovery.DiscoveryScreen
import com.example.profilediscovery.ui.discovery.DiscoveryViewModel
import com.example.profilediscovery.ui.favorites.FavoritesScreen
import com.example.profilediscovery.ui.profile.EditProfileScreen
import com.example.profilediscovery.ui.profile.MyProfileScreen
import com.example.profilediscovery.ui.discovery.ProfileDetailScreen
import com.example.profilediscovery.ui.profile.ProfileViewModel
import com.example.profilediscovery.ui.quote.QuoteScreen
import com.example.profilediscovery.ui.quote.QuoteViewModel
import com.example.profilediscovery.ui.settings.SettingsScreen
import com.example.profilediscovery.ui.settings.SettingsViewModel
import com.example.profilediscovery.ui.splash.SplashScreen

@Composable
fun ProfileDiscoveryNavGraph(
    sessionManager: SessionManager,
    profileRepository: ProfileRepository,
    discoveryRepository: DiscoveryRepository,
    quoteRepository: QuoteRepository
) {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            val currentEntry by navController.currentBackStackEntryAsState()
            val currentRoute = currentEntry?.destination?.route

            val mainRoutes = listOf(
                Screen.Discovery.route,
                Screen.Favorites.route,
                Screen.Quote.route,
                Screen.MyProfile.route,
                Screen.Settings.route
            )

            if (currentRoute in mainRoutes) {
                NavigationBar {
                    bottomNavScreens.forEach { screen ->
                        NavigationBarItem(
                            selected = currentRoute == screen.route,
                            onClick = {
                                navController.navigate(screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Icon(screenIcon(screen), contentDescription = screenLabel(screen)) },
                            label = { Text(screenLabel(screen)) }
                        )
                    }
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Splash.route,
            modifier = Modifier.padding(padding)
        ) {

            composable(Screen.Splash.route) {
                SplashScreen(
                    sessionManager = sessionManager,
                    onSessionResolved = { isLoggedIn ->
                        val destination = if (isLoggedIn) Screen.Discovery.route else Screen.Login.route
                        navController.navigate(destination) {
                            popUpTo(Screen.Splash.route) { inclusive = true }
                        }
                    }
                )
            }

            composable(Screen.Login.route) {
                LoginScreen(
                    sessionManager = sessionManager,
                    onLoginSuccess = {
                        navController.navigate(Screen.Discovery.route) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                        }
                    },
                    onNavigateToRegister = { navController.navigate(Screen.Register.route) },
                    onNavigateToForgotPassword = { navController.navigate(Screen.ForgotPassword.route) }
                )
            }
            composable(Screen.Register.route) {
                RegisterScreen(
                    sessionManager = sessionManager,
                    onRegisterSuccess = {
                        navController.navigate(Screen.Discovery.route) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                        }
                    },
                    onNavigateToLogin = { navController.popBackStack() }
                )
            }
            composable(Screen.ForgotPassword.route) {
                ForgotPasswordScreen(
                    onBack = { navController.popBackStack() },
                    onResetSuccess = { navController.popBackStack() }
                )
            }

            composable(Screen.Discovery.route) {
                val discoveryViewModel: DiscoveryViewModel = viewModel(
                    factory = DiscoveryViewModel.Factory(discoveryRepository, sessionManager.getUserId())
                )
                DiscoveryScreen(
                    viewModel = discoveryViewModel,
                    onProfileClick = { id ->
                        navController.navigate(Screen.ProfileDetail.createRoute(id))
                    }
                )
            }
            composable(Screen.Favorites.route) {
                val discoveryViewModel: DiscoveryViewModel = viewModel(
                    factory = DiscoveryViewModel.Factory(discoveryRepository, sessionManager.getUserId())
                )
                FavoritesScreen(
                    viewModel = discoveryViewModel,
                    onProfileClick = { id ->
                        navController.navigate(Screen.ProfileDetail.createRoute(id))
                    }
                )
            }
            composable(Screen.MyProfile.route) {
                val profileViewModel: ProfileViewModel = viewModel(
                    factory = ProfileViewModel.Factory(profileRepository, sessionManager.getUserId())
                )
                MyProfileScreen(
                    viewModel = profileViewModel,
                    onEditProfile = { navController.navigate(Screen.EditProfile.route) }
                )
            }
            composable(Screen.Quote.route) {
                val quoteViewModel: QuoteViewModel = viewModel(
                    factory = QuoteViewModel.Factory(quoteRepository)
                )
                QuoteScreen(viewModel = quoteViewModel)
            }
            composable(Screen.Settings.route) {
                val settingsViewModel: SettingsViewModel = viewModel(
                    factory = SettingsViewModel.Factory(sessionManager)
                )
                SettingsScreen(
                    viewModel = settingsViewModel,
                    onLoggedOut = {
                        navController.navigate(Screen.Login.route) {
                            popUpTo(0) { inclusive = true }
                        }
                    }
                )
            }

            composable(Screen.EditProfile.route) {
                val profileViewModel: ProfileViewModel = viewModel(
                    factory = ProfileViewModel.Factory(profileRepository, sessionManager.getUserId())
                )
                EditProfileScreen(
                    viewModel = profileViewModel,
                    onBack = { navController.popBackStack() },
                    onSaved = { navController.popBackStack() }
                )
            }
            composable(
                route = Screen.ProfileDetail.route,
                arguments = listOf(navArgument("profileId") { })
            ) { backStackEntry ->
                val profileId = backStackEntry.arguments?.getString("profileId") ?: ""
                val discoveryViewModel: DiscoveryViewModel = viewModel(
                    factory = DiscoveryViewModel.Factory(discoveryRepository, sessionManager.getUserId())
                )
                ProfileDetailScreen(
                    profileId = profileId,
                    viewModel = discoveryViewModel,
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}

private fun screenIcon(screen: Screen) = when (screen) {
    Screen.Discovery -> Icons.Filled.Search
    Screen.Favorites -> Icons.Filled.Favorite
    Screen.MyProfile -> Icons.Filled.Person
    Screen.Quote -> Icons.Filled.FormatQuote
    Screen.Settings -> Icons.Filled.Settings
    else -> Icons.Filled.Search
}

private fun screenLabel(screen: Screen) = when (screen) {
    Screen.Discovery -> "Discover"
    Screen.Favorites -> "Saved"
    Screen.MyProfile -> "Profile"
    Screen.Quote -> "Quote"
    Screen.Settings -> "Settings"
    else -> ""
}
