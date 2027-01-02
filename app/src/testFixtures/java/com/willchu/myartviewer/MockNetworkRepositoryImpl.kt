package com.willchu.myartviewer

import com.willchu.myartviewer.domains.details.NetworkRepository
import com.willchu.myartviewer.domains.shared.models.Artwork

class MockNetworkRepositoryImpl : NetworkRepository {
    override suspend fun fetchArtwork(id: Int): Artwork {
        return Artwork(
            id = id,
            title = "String",
            author = "Author",
            imageLink = "https://www.artic.edu/iiif/2/unique-identifier/full/843,/0/default.jpg",
            previewDescription = "Description",
            description = "Description",
            date = "Date",
            medium = "Medium used",
            dimensions = "Dimensions",
            origin = "Origin",
            department = "Department",
            credit = "Credit",
            isPublicDomain = id % 2 == 0
        )
    }
}