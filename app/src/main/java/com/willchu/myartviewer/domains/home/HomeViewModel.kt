package com.willchu.myartviewer.domains.home

import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.cachedIn
import androidx.paging.map
import com.willchu.myartviewer.domains.shared.KtorClient
import com.willchu.myartviewer.domains.shared.NetworkService
import com.willchu.myartviewer.domains.shared.NetworkServiceProtocol
import com.willchu.myartviewer.domains.shared.ScreenState
import com.willchu.myartviewer.domains.shared.models.ArtworkSummary
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.Int
import kotlin.time.Duration.Companion.milliseconds

class HomeViewModel(
    private val networkService: NetworkServiceProtocol = NetworkService(client = KtorClient.getClient())
): ViewModel() {
    private val _query = MutableStateFlow("")
    val query: StateFlow<String>
        get() = _query.asStateFlow()
    @OptIn(ExperimentalCoroutinesApi::class, FlowPreview::class)
    private val artworkSummaryPagerFlow: Flow<PagingData<ArtworkSummary>> = query
        .debounce(300.milliseconds)
        .flatMapLatest {
            Log.i("ASD", it)
            Pager(
                config = PagingConfig(
                    initialLoadSize = 36,
                    pageSize = 12,
                    enablePlaceholders = true
                ),
                initialKey = 1,
                pagingSourceFactory = {
                    ArtworkSummaryPagingSource(
                        networkService = networkService,
                        query = it
                    )
                }
            ).flow
        }.cachedIn(viewModelScope)
    private val _favoriteArtworkSummaryList = MutableStateFlow<List<ArtworkSummary>>(value = listOf())
    val favoriteArtworkSummaryList: StateFlow<List<ArtworkSummary>>
        get() = _favoriteArtworkSummaryList.asStateFlow()
    val artworkSummaryPagingData: Flow<PagingData<ArtworkSummary>> = combine(artworkSummaryPagerFlow, _favoriteArtworkSummaryList)
    { summaries, favorites ->
        val favIds = favorites.map { it.id }.toSet()
        summaries.map { it.copy(isFavorite = it.id in favIds) }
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

    fun updateQuery(query: String) {
        _query.value = query
    }
}