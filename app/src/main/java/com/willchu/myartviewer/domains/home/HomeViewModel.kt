package com.willchu.myartviewer.domains.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.willchu.myartviewer.domains.shared.NetworkService
import com.willchu.myartviewer.domains.shared.ScreenState
import kotlinx.coroutines.launch

class HomeViewModel: ViewModel() {
    var screenState = ScreenState.LOADING
    val networkService = NetworkService()
    fun fetchArtworkSummaries(page: Int) {
        viewModelScope.launch {
            networkService.fetchArtWorkSummaries(page = page)
        }
    }
}