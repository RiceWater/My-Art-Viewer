package com.willchu.myartviewer.domains.shared

import com.willchu.myartviewer.domains.shared.models.ArtworkSummary
import com.willchu.myartviewer.domains.shared.models.toDomain
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

interface NetworkRepositoryProtocol {
    suspend fun fetchArtWorkSummaries(page: Int): Flow<List<ArtworkSummary>>
}

class NetworkRepository(
    private val networkService: NetworkServiceProtocol
): NetworkRepositoryProtocol {
    override suspend fun fetchArtWorkSummaries(page: Int): Flow<List<ArtworkSummary>> = flow {
        emit(
            networkService
                .fetchArtworkSummaries(page = page)
                .data
                .map { it.toDomain() }
        )
    }
}

class MockNetworkRepository: NetworkRepositoryProtocol {
    override suspend fun fetchArtWorkSummaries(page: Int): Flow<List<ArtworkSummary>> = flow {
        emit(List(12) { index ->
            ArtworkSummary(
                id = index,
                title = "String",
                author =  "String",
                imageId = "String",
                link = "String",
                isFavorite = false
            )
        })
    }

}