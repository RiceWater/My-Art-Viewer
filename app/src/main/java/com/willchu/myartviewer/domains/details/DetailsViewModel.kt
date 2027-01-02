package com.willchu.myartviewer.domains.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.willchu.myartviewer.domains.shared.KtorClient
import com.willchu.myartviewer.domains.shared.NetworkService
import com.willchu.myartviewer.domains.shared.models.Artwork
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

sealed interface DetailsUiState {
    object Loading : DetailsUiState
    data class NotLoading(val artwork: Artwork) : DetailsUiState
    object Error : DetailsUiState
}

class DetailsViewModel(
    val networkRepositoryImpl: NetworkRepository = NetworkRepositoryImpl(
        networkService = NetworkService(
            client = KtorClient.getClient()
        ),
        artworkResponseMapper = ArtworkResponseMapperImpl()
    )
) : ViewModel() {
    private val _uiStateFlow: MutableStateFlow<DetailsUiState> =
        MutableStateFlow(DetailsUiState.Loading)
    val uiStateFlow: StateFlow<DetailsUiState>
        get() = _uiStateFlow.asStateFlow()

    fun fetchArtwork(id: Int) {
        viewModelScope.launch {
            val artwork = networkRepositoryImpl.fetchArtwork(id = id)
            _uiStateFlow.update { DetailsUiState.NotLoading(artwork = artwork) }
        }
    }
}