package com.example.profilediscovery.ui.splash

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.profilediscovery.common.SessionManager

@Composable
fun SplashScreen(
    sessionManager: SessionManager,
    onSessionResolved: (isLoggedIn: Boolean) -> Unit
) {
    val viewModel = remember { SplashViewModel() }

    LaunchedEffect(Unit) {
        viewModel.checkSessionWithDelay {
            val isLoggedIn = sessionManager.isUserLoggedIn()
            onSessionResolved(isLoggedIn)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0D47A1)),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "Profile Discovery",
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.Medium,
                style = MaterialTheme.typography.headlineMedium
            )
            Spacer(modifier = Modifier.height(20.dp))
            CircularProgressIndicator(color = Color.White)
        }
    }
}