package com.willchu.myartviewer.domains.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.willchu.myartviewer.R
import com.willchu.myartviewer.domains.home.components.ArtworkSummaryScrollView
import com.willchu.myartviewer.domains.shared.components.NoInternetView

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
                    NoInternetView(
                        onClick = { artworkSummaryPagingItems.retry() },
                        modifier = Modifier.fillMaxSize()
                    )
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

