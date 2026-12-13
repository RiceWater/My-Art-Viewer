package com.willchu.myartviewer.domains.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.willchu.myartviewer.domains.shared.KtorClient
import com.willchu.myartviewer.domains.shared.NetworkRepository
import com.willchu.myartviewer.domains.shared.NetworkRepositoryProtocol
import com.willchu.myartviewer.domains.shared.NetworkService
import com.willchu.myartviewer.domains.shared.ScreenState
import com.willchu.myartviewer.domains.shared.models.ArtworkSummary
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.Int

class HomeViewModel(
    private val networkRepository: NetworkRepositoryProtocol =
        NetworkRepository(
            networkService = NetworkService(
                client = KtorClient.getClient()
            )
        )
): ViewModel() {
    var screenState = ScreenState.LOADING
    private val _artworkSummaryList: MutableStateFlow<List<ArtworkSummary>> = MutableStateFlow(listOf())
    val artworkSummaryList: StateFlow<List<ArtworkSummary>>
            get() = _artworkSummaryList.asStateFlow()

    private var page = 1

    init {
        fetchArtworkSummaries(page = page)
    }

    fun fetchArtworkSummaries(page: Int) {
        viewModelScope.launch {
            networkRepository.fetchArtWorkSummaries(page = page)
                .collect { list ->
                    _artworkSummaryList.value = list
                    screenState = ScreenState.COMPLETE
                }
        }
    }

    fun toggleFavorite(id: Int) {
        _artworkSummaryList.update { current ->
            current.map {
                if (it.id == id) {
                    it.copy(isFavorite = !it.isFavorite)
                } else {
                    it
                }
            }
        }
    }
}