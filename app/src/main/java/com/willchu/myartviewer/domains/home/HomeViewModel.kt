package com.willchu.myartviewer.domains.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.willchu.myartviewer.domains.shared.ArtworkSummaryResponse
import com.willchu.myartviewer.domains.shared.KtorClient
import com.willchu.myartviewer.domains.shared.NetworkService
import com.willchu.myartviewer.domains.shared.ScreenState
import kotlinx.coroutines.launch

class HomeViewModel: ViewModel() {
    var screenState = ScreenState.LOADING
    val networkService = NetworkService(client = KtorClient.getClient())
    var artworkSummaryList: List<ArtworkSummaryResponse> = listOf()
    fun fetchArtworkSummaries(page: Int) {
        viewModelScope.launch {
            artworkSummaryList = networkService.fetchArtWorkSummaries(page = page).data
        }
    }
}