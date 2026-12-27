package com.willchu.myartviewer.domains.shared

import com.willchu.myartviewer.domains.shared.models.ArtworkSummary
import com.willchu.myartviewer.domains.shared.models.toDomain
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

interface NetworkRepositoryProtocol {
    suspend fun fetchArtWorkSummaries(page: Int): Flow<List<ArtworkSummary>>
}