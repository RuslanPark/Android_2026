package com.example.task11.ui.details

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.example.task11.R
import com.example.task11.domain.AppDetails

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppDetailsScreen(
    onBackClick: () -> Unit,
    viewModel: AppDetailsViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    val title = (state as? AppDetailsState.Content)?.appDetails?.name.orEmpty()
                    Text(text = title, maxLines = 1, overflow = TextOverflow.Ellipsis)
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(painterResource(R.drawable.ic_arrow_back), contentDescription = "Назад")
                    }
                },
                actions = {
                    val content = state as? AppDetailsState.Content
                    if (content != null) {
                        IconButton(onClick = viewModel::toggleWishlist) {
                            Icon(
                                painter = painterResource(
                                    if (content.isInWishlist) R.drawable.ic_favorite else R.drawable.ic_favorite_border
                                ),
                                contentDescription = if (content.isInWishlist) {
                                    "Удалить из вишлиста"
                                } else {
                                    "Добавить в вишлист"
                                },
                                tint = if (content.isInWishlist) {
                                    MaterialTheme.colorScheme.error
                                } else {
                                    MaterialTheme.colorScheme.onSurface
                                },
                            )
                        }
                    }
                },
            )
        },
    ) { innerPadding ->
        val modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
        when (val current = state) {
            AppDetailsState.Loading -> Box(modifier, contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }

            AppDetailsState.Error -> Column(
                modifier = modifier.padding(24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text("Не удалось загрузить приложение", style = MaterialTheme.typography.titleMedium)
                Button(onClick = viewModel::loadAppDetails, modifier = Modifier.padding(top = 16.dp)) {
                    Text("Повторить")
                }
            }

            is AppDetailsState.Content -> AppDetailsContent(
                appDetails = current.appDetails,
                descriptionCollapsed = current.descriptionCollapsed,
                onDescriptionToggle = viewModel::toggleDescription,
                modifier = modifier,
            )
        }
    }
}

@Composable
private fun AppDetailsContent(
    appDetails: AppDetails,
    descriptionCollapsed: Boolean,
    onDescriptionToggle: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            AsyncImage(
                model = appDetails.iconUrl,
                contentDescription = appDetails.name,
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(16.dp)),
            )
            Column(modifier = Modifier.padding(start = 16.dp)) {
                Text(text = appDetails.name, style = MaterialTheme.typography.titleLarge)
                Text(
                    text = appDetails.developer,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary,
                )
                Text(
                    text = "${appDetails.category} · ${appDetails.ageRating}+ · ${appDetails.sizeMb} МБ",
                    style = MaterialTheme.typography.bodySmall,
                )
            }
        }

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            items(appDetails.screenshotUrls) { url ->
                AsyncImage(
                    model = url,
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .width(140.dp)
                        .height(240.dp)
                        .clip(RoundedCornerShape(12.dp)),
                )
            }
        }

        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
            Text(text = "Описание", style = MaterialTheme.typography.titleMedium)
            Text(
                text = appDetails.description,
                style = MaterialTheme.typography.bodyMedium,
                maxLines = if (descriptionCollapsed) 3 else Int.MAX_VALUE,
                overflow = TextOverflow.Ellipsis,
            )
            TextButton(onClick = onDescriptionToggle) {
                Text(if (descriptionCollapsed) "Подробнее" else "Свернуть")
            }
        }
    }
}
