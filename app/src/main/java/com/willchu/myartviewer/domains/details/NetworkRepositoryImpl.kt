package com.willchu.myartviewer.domains.details

import com.willchu.myartviewer.domains.shared.NetworkServiceProtocol
import com.willchu.myartviewer.domains.shared.models.Artwork

interface NetworkRepository {
    suspend fun fetchArtwork(id: Int): Artwork
}

class NetworkRepositoryImpl(
    val networkService: NetworkServiceProtocol,
    val artworkResponseMapper: ArtworkResponseMapper
) : NetworkRepository {
    override suspend fun fetchArtwork(id: Int): Artwork {
        val result = networkService.fetchArtwork(id)
        return artworkResponseMapper.toDomain(response = result.data)
    }
}