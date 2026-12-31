package com.willchu.myartviewer.domains.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.willchu.myartviewer.domains.shared.models.Artwork
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class DetailsViewModel(
    val networkRepositoryImpl: NetworkRepository
) : ViewModel() {

    private val _screenState = MutableStateFlow(ScreenState.LOADING)
    val screenState: StateFlow<ScreenState>
        get() = _screenState.asStateFlow()

    private val _uiStateFlow: MutableStateFlow<Artwork?> = MutableStateFlow(null)
    val uiStateFlow: StateFlow<Artwork?>
        get() = _uiStateFlow.asStateFlow()

    fun fetchArtwork(id: Int) {
        viewModelScope.launch {
            val artwork = networkRepositoryImpl.fetchArtwork(id = id)
            _uiStateFlow.update { artwork }
            _screenState.update { ScreenState.NOTLOADING }
        }
    }
}