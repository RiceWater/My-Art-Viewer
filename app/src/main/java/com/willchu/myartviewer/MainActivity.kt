package com.willchu.myartviewer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSearchBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.itemKey
import coil3.compose.AsyncImage
import com.willchu.myartviewer.domains.home.HomeViewModel
import com.willchu.myartviewer.domains.shared.models.ArtworkSummary
import com.willchu.myartviewer.ui.theme.MyArtViewerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyArtViewerTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    HomeScreen(
                        modifier = Modifier
                            .padding(innerPadding)
                            .background(MaterialTheme.colorScheme.surface)
                            .padding(16.dp)
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = viewModel()
) {
    val artworkSummaryPagingItems = viewModel.artworkSummaryPagingData.collectAsLazyPagingItems()
    val hasInitialFetchCompleted by viewModel.hasInitialFetchCompleted.collectAsState()

    LaunchedEffect(artworkSummaryPagingItems.loadState.refresh) {
        if (artworkSummaryPagingItems.loadState.refresh == LoadState.NotLoading(false)) {
            viewModel.updateHasInitialFetchCompleted()
        }
    }
    if (!hasInitialFetchCompleted && artworkSummaryPagingItems.loadState.refresh is LoadState.Loading) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
    } else {
        Column(
            modifier = modifier,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            val searchBarState = rememberSearchBarState()
            val query by viewModel.query.collectAsState()
            SearchBar(
                state = searchBarState,
                inputField = {
                    SearchBarDefaults.InputField(
                        query = query,
                        onQueryChange = { viewModel.updateQuery(it) },
                        onSearch = { },
                        expanded = false,
                        onExpandedChange = { },
                        placeholder = {
                            Text("Search artworks or artists")
                        },
                        leadingIcon = {
                            Icon(
                                painter = painterResource(R.drawable.search),
                                contentDescription = "search"
                            )
                        }
                    )
                },
                modifier = Modifier.fillMaxWidth()
            )

            when (artworkSummaryPagingItems.loadState.refresh) {
                is LoadState.Loading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }

                is LoadState.Error -> {
                    Column(
                        verticalArrangement = Arrangement.SpaceAround,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(16.dp),
                        ) {
                            Image(
                                painter = painterResource(R.drawable.no_internet),
                                contentDescription = stringResource(R.string.no_internet),
                                modifier = Modifier.size(64.dp)
                            )
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    stringResource(R.string.cannot_reach_museum),
                                    style = MaterialTheme.typography.titleMedium,
                                    textAlign = TextAlign.Center
                                )
                                Text(
                                    stringResource(R.string.check_internet_try_again),
                                    style = MaterialTheme.typography.bodyMedium,
                                    textAlign = TextAlign.Center
                                )
                            }
                            Button(onClick = {
                                artworkSummaryPagingItems.retry()
                            }) {
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Icon(
                                        painterResource(R.drawable.refresh),
                                        contentDescription = stringResource(R.string.retry),
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Text(
                                        stringResource(R.string.retry),
                                        style = MaterialTheme.typography.labelLarge
                                    )
                                }
                            }
                        }
                    }
                }

                else -> {
                    ArtworkSummaryScrollView(
                        artworkSummaryPagingItems = artworkSummaryPagingItems,
                        onToggleFavorite = viewModel::toggleFavorite,
                        modifier = Modifier
                            .fillMaxWidth()
                    )
                }
            }
        }
    }
}

@Composable
fun ArtworkSummaryScrollView(
    artworkSummaryPagingItems: LazyPagingItems<ArtworkSummary>,
    modifier: Modifier = Modifier,
    onToggleFavorite: (ArtworkSummary) -> Unit,
) {
    LazyColumn(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(
            count = artworkSummaryPagingItems.itemCount,
            key = artworkSummaryPagingItems.itemKey { it.id },
            itemContent = { index ->
                val artworkSummary = artworkSummaryPagingItems[index]
                if (artworkSummary != null) {
                    ArtworkSummaryCardView(
                        artworkSummary = artworkSummary,
                        onToggleFavorite = { onToggleFavorite(artworkSummary) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(size = 8.dp))
                            .background(MaterialTheme.colorScheme.surfaceContainerLow)
                            .border(
                                width = 1.dp,
                                color = MaterialTheme.colorScheme.outlineVariant,
                                shape = RoundedCornerShape(size = 8.dp)
                            )
                    )
                } else {
                    Text("Placeholder")
                }
            }
        )
        if (artworkSummaryPagingItems.loadState.append is LoadState.Loading) {
            item {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(96.dp)
                ) {
                    CircularProgressIndicator()
                }
            }
        } else if (artworkSummaryPagingItems.loadState.append is LoadState.Error) {
            item {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(96.dp)
                ) {
                    Button(
                        onClick = {
                            artworkSummaryPagingItems.retry()
                        },
                    ) {
                        Row {
                            Icon(
                                painterResource(R.drawable.refresh),
                                contentDescription = stringResource(R.string.retry),
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                stringResource(R.string.retry),
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ArtworkSummaryCardView(
    artworkSummary: ArtworkSummary,
    modifier: Modifier = Modifier,
    onToggleFavorite: () -> Unit,
) {
    Column(
        modifier = modifier
    ) {
        Box {
            val iconResource =
                if (!artworkSummary.isFavorite) R.drawable.favorite else R.drawable.favorite_filled
            AsyncImage(
                model = artworkSummary.imageLink,
                contentDescription = null,
                error = painterResource(R.drawable.wall_art),
                modifier = Modifier
                    .fillMaxWidth()
                    .size(width = 250.dp, height = 250.dp)
            )
            Button(
                onClick = onToggleFavorite,
                contentPadding = PaddingValues.Zero,
                shape = CircleShape,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .size(40.dp)
                    .windowInsetsPadding(
                        insets = WindowInsets(right = 8.dp, top = 8.dp)
                    )
            ) {
                Icon(
                    painter = painterResource(iconResource),
                    contentDescription = "",
                    modifier = Modifier.size(20.dp)
                )
            }
        }
        Column(
            verticalArrangement = Arrangement.spacedBy(4.dp),
            modifier = Modifier
                .padding(16.dp)
        ) {
            Text(
                text = artworkSummary.title,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = artworkSummary.author,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}