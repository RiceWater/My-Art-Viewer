package com.willchu.myartviewer.domains.details

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.willchu.myartviewer.domains.shared.components.CenteredLoadingView
import com.willchu.myartviewer.domains.shared.components.NoInternetView

@Composable
fun DetailsScreen(
    artworkId: Int,
    modifier: Modifier = Modifier,
    viewModel: DetailsViewModel = viewModel()
) {
    val screenState by viewModel.screenState.collectAsState()
    LaunchedEffect(artworkId) {
        viewModel.fetchArtwork(id = artworkId)
    }
    when (screenState) {
        ScreenState.LOADING -> {
            CenteredLoadingView(modifier = Modifier.fillMaxSize())
        }

        ScreenState.ERROR -> {
            NoInternetView(onClick = { viewModel.fetchArtwork(id = artworkId) })
        }

        else -> {
            val uiState = viewModel.uiStateFlow.collectAsState()
            uiState.value?.let { artwork ->

            }
        }
    }
}
