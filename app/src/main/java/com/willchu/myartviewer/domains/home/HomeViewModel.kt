package com.willchu.myartviewer.domains.home

import androidx.lifecycle.ViewModel
import com.willchu.myartviewer.domains.shared.ScreenState
class HomeViewModel: ViewModel() {
    var screenState = ScreenState.LOADING

    fun fetchArtworkSummaries(page: Int) {

    }
}