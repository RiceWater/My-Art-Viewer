package com.willchu.myartviewer.domains.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.willchu.myartviewer.domains.shared.KtorClient
import com.willchu.myartviewer.domains.shared.NetworkRepository
import com.willchu.myartviewer.domains.shared.NetworkService
import com.willchu.myartviewer.domains.shared.ScreenState
import com.willchu.myartviewer.domains.shared.models.ArtworkSummary
import kotlinx.coroutines.launch

class HomeViewModel: ViewModel() {
    var screenState = ScreenState.LOADING
    val networkRepository = NetworkRepository(networkService = NetworkService(client = KtorClient.getClient()))
    var artworkSummaryDTOList: List<ArtworkSummary> = listOf()
    fun fetchArtworkSummaries(page: Int) {
        viewModelScope.launch {
            artworkSummaryDTOList = networkRepository.fetchArtWorkSummaries(page = page)
        }
    }
}