package com.willchu.myartviewer.domains.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.willchu.myartviewer.domains.shared.KtorClient
import com.willchu.myartviewer.domains.shared.NetworkRepository
import com.willchu.myartviewer.domains.shared.NetworkService
import com.willchu.myartviewer.domains.shared.ScreenState
import com.willchu.myartviewer.domains.shared.models.ArtworkSummary
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel(
    private val networkRepository: NetworkRepository =
        NetworkRepository(
            networkService = NetworkService(
                client = KtorClient.getClient()
            )
        )
): ViewModel() {
    var screenState = ScreenState.LOADING
    var artworkSummaryDTOList: MutableStateFlow<List<ArtworkSummary>> = MutableStateFlow(listOf())
    fun fetchArtworkSummaries(page: Int) {
        viewModelScope.launch {
            networkRepository.fetchArtWorkSummaries(page = page)
                .collect { list ->
                    artworkSummaryDTOList.update { current ->
                        current
                        TODO("Convert all to flow and stateflow and then mock test")
                        TODO("Basically, learn flow types and dispatchers")
                    }
                }
        }
    }
}