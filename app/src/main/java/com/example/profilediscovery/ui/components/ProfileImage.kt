package com.example.profilediscovery.ui.components

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

@SuppressLint("DiscouragedApi")
@Composable
fun ProfileImage(
    imageUrl: String?,
    modifier: Modifier = Modifier,
    size: Dp = 64.dp
) {
    val context = LocalContext.current

    val model = remember(imageUrl) {
        if (imageUrl != null && !imageUrl.startsWith("http") && !imageUrl.startsWith("content") && !imageUrl.startsWith("file")) {
            context.resources.getIdentifier(imageUrl, "drawable", context.packageName).let { id ->
                if (id != 0) id else imageUrl
            }
        } else {
            imageUrl
        }
    }

    AsyncImage(
        model = model,
        contentDescription = "Profile picture",
        contentScale = ContentScale.Crop,
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.primaryContainer)
    )
}
