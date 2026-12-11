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
import kotlinx.coroutines.launch

class HomeViewModel(
    private val networkRepository: NetworkRepositoryProtocol =
        NetworkRepository(
            networkService = NetworkService(
                client = KtorClient.getClient()
            )
        )
): ViewModel() {
    var screenState = ScreenState.LOADING
    var artworkSummaryList: MutableStateFlow<List<ArtworkSummary>> = MutableStateFlow(listOf())
    fun fetchArtworkSummaries(page: Int) {
        viewModelScope.launch {
            networkRepository.fetchArtWorkSummaries(page = page)
                .collect { list ->
                    artworkSummaryList.value = list
                    screenState = ScreenState.COMPLETE
                }
        }
    }

}