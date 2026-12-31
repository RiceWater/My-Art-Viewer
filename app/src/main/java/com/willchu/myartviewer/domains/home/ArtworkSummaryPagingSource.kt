package com.willchu.myartviewer.domains.home

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.willchu.myartviewer.domains.shared.NetworkServiceProtocol
import com.willchu.myartviewer.domains.shared.models.ArtworkSummary
import com.willchu.myartviewer.domains.shared.models.toDomain

class ArtworkSummaryPagingSource(
    val networkService: NetworkServiceProtocol,
    val query: String
): PagingSource<Int, ArtworkSummary>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, ArtworkSummary> {
        try {
            val page = params.key ?: 1
            val result = networkService.fetchArtworkSummaries(page = page, query = query)
            val artworkSummaryList = result.data.map { it.toDomain() }
            return LoadResult.Page(
                data = artworkSummaryList,
                nextKey = if (artworkSummaryList.isEmpty()) null else page + 1,
                prevKey = if (page - 1 < 1) null else page - 1
            )
        } catch (e: Exception) {
            return LoadResult.Error(throwable = e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, ArtworkSummary>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            val anchorPage = state.closestPageToPosition(anchorPosition)
            anchorPage?.prevKey?.plus(1) ?: anchorPage?.nextKey?.minus(1)
        }
    }
}