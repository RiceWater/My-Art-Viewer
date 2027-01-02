package com.willchu.myartviewer.details

import com.willchu.myartviewer.MockNetworkService
import com.willchu.myartviewer.domains.details.ArtworkResponseMapperImpl
import com.willchu.myartviewer.domains.details.NetworkRepositoryImpl
import com.willchu.myartviewer.domains.shared.models.Artwork
import kotlinx.coroutines.test.runTest
import org.junit.Test
import kotlin.test.assertEquals

class NetworkRepositoryImplTests {

    @Test
    fun `when fetching artwork, it will return Artwork with matching id`() = runTest {
        val repository = NetworkRepositoryImpl(
            networkService = MockNetworkService(),
            artworkResponseMapper = ArtworkResponseMapperImpl(parseHtmlToString = { it })
        )
        val result = repository.fetchArtwork(id = 1)
        val expectedResult = Artwork(
            id = 1,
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
            isPublicDomain = false
        )
        assertEquals(expectedResult.id, result.id)
    }
}