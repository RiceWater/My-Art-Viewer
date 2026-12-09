package com.willchu.myartviewer.domains.shared

import com.willchu.myartviewer.domains.shared.models.ArtworkSummary
import com.willchu.myartviewer.domains.shared.models.toDomain

class NetworkRepository(private val networkService: NetworkServiceProtocol) {

    suspend fun fetchArtWorkSummaries(page: Int): List<ArtworkSummary> = networkService
        .fetchArtWorkSummaries(page = page)
        .data
        .map { it.toDomain() }
}