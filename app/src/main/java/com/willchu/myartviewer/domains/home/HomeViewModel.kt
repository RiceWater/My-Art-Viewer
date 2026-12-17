package com.willchu.myartviewer.domains.home

import android.util.Log
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.cachedIn
import androidx.paging.map
import com.willchu.myartviewer.domains.shared.KtorClient
import com.willchu.myartviewer.domains.shared.NetworkRepository
import com.willchu.myartviewer.domains.shared.NetworkRepositoryProtocol
import com.willchu.myartviewer.domains.shared.NetworkService
import com.willchu.myartviewer.domains.shared.ScreenState
import com.willchu.myartviewer.domains.shared.models.ArtworkSummary
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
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
    private val _artworkSummaryList: MutableStateFlow<List<ArtworkSummary>> =
        MutableStateFlow(listOf())
    val artworkSummaryList: StateFlow<List<ArtworkSummary>>
        get() = _artworkSummaryList.asStateFlow()

    private val artworkSummaryPagerFlow: Flow<PagingData<ArtworkSummary>> = Pager(
        config = PagingConfig(
            initialLoadSize = 36,
            pageSize = 12,
            enablePlaceholders = true
        ),
        initialKey = 1,
        pagingSourceFactory = {
            ArtworkSummaryPagingSource(
                networkService = NetworkService(client = KtorClient.getClient()),
                query = ""
            )
        }
    ).flow.cachedIn(viewModelScope)

    private val _favoriteArtworkSummaryList = MutableStateFlow<List<ArtworkSummary>>(value = listOf())
    val favoriteArtworkSummaryList: StateFlow<List<ArtworkSummary>>
        get() = _favoriteArtworkSummaryList.asStateFlow()


    val artworkSummaryPagingData: Flow<PagingData<ArtworkSummary>> = combine(artworkSummaryPagerFlow, _favoriteArtworkSummaryList)
    { summaries, favorites ->
        val favIds = favorites.map { it.id }.toSet()
        summaries.map { it.copy(isFavorite = it.id in favIds) }
    }

    init {
        fetchArtworkSummaries(page = 1)
    }

    fun fetchArtworkSummaries(page: Int) {
        viewModelScope.launch {
            networkRepository.fetchArtWorkSummaries(page = page)
                .collect { list ->
                    _artworkSummaryList.update { current ->
                        current.plus(list)
                    }
                    screenState = ScreenState.COMPLETE
                }
        }
    }

    fun toggleFavorite(summary: ArtworkSummary) {
        _favoriteArtworkSummaryList.update { current ->
            if (current.contains(summary)) {
                current.filter { (it.id != summary.id) }
            } else {
                current + summary.copy(isFavorite = true)
            }
        }
    }
}