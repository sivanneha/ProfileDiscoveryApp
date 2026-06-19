package com.example.profilediscovery

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.room.Room
import com.example.profilediscovery.common.SessionManager
import com.example.profilediscovery.data.local.AppDatabase
import com.example.profilediscovery.data.remote.QuoteApiService
import com.example.profilediscovery.data.repository.DiscoveryRepository
import com.example.profilediscovery.data.repository.ProfileRepository
import com.example.profilediscovery.data.repository.QuoteRepository
import com.example.profilediscovery.ui.navigation.ProfileDiscoveryNavGraph
import com.example.profilediscovery.ui.theme.ProfileDiscoveryTheme
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : ComponentActivity() {

    private lateinit var sessionManager: SessionManager
    private lateinit var database: AppDatabase
    private lateinit var profileRepository: ProfileRepository
    private lateinit var discoveryRepository: DiscoveryRepository
    private lateinit var quoteRepository: QuoteRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)

        sessionManager = SessionManager(applicationContext)

        database = Room.databaseBuilder(
                applicationContext,
                AppDatabase::class.java,
                AppDatabase.DATABASE_NAME
            ).fallbackToDestructiveMigration(false).build()

        val retrofit = Retrofit.Builder()
            .baseUrl("https://dummyjson.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        val quoteApiService = retrofit.create(QuoteApiService::class.java)

        profileRepository = ProfileRepository(database.profileDao(), applicationContext)
        discoveryRepository = DiscoveryRepository(database.discoverProfileDao(), database.profileDao())
        quoteRepository = QuoteRepository(quoteApiService)

        enableEdgeToEdge()

        setContent {
            val isDarkMode by sessionManager.isDarkModeEnabled.collectAsState(initial = false)

            ProfileDiscoveryTheme(darkTheme = isDarkMode) {
                Surface(modifier = Modifier.fillMaxSize()) {
                    ProfileDiscoveryNavGraph(
                        sessionManager = sessionManager,
                        profileRepository = profileRepository,
                        discoveryRepository = discoveryRepository,
                        quoteRepository = quoteRepository
                    )
                }
            }
        }
    }
}
