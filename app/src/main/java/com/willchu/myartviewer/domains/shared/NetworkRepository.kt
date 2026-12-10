package com.willchu.myartviewer.domains.shared

import com.willchu.myartviewer.domains.shared.models.ArtworkSummary
import com.willchu.myartviewer.domains.shared.models.toDomain
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.stateIn

interface NetworkRepositoryProtocol {
    suspend fun fetchArtWorkSummaries(page: Int): Flow<List<ArtworkSummary>>
}
class NetworkRepository(
    private val networkService: NetworkServiceProtocol
): NetworkRepositoryProtocol {
    override suspend fun fetchArtWorkSummaries(page: Int): Flow<List<ArtworkSummary>> = flow {
        networkService
            .fetchArtWorkSummaries(page = page)
            .data
            .map { it.toDomain() }
    }
}

class MockNetworkRepository: NetworkRepositoryProtocol {
    override suspend fun fetchArtWorkSummaries(page: Int): Flow<List<ArtworkSummary>> = flow {
        listOf<ArtworkSummary>()
    }
}