package com.willchu.myartviewer.domains.home

import androidx.lifecycle.ViewModel

class HomeViewModel: ViewModel() {
    var screenState = ScreenState.LOADING

}

enum class ScreenState {
    LOADING, COMPLETE, ERROR, EMPTY
}