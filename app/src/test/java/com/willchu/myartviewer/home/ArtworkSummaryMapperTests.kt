package com.willchu.myartviewer.home

import com.willchu.myartviewer.domains.shared.models.ArtworkSummary
import com.willchu.myartviewer.domains.shared.models.ArtworkSummaryResponse
import com.willchu.myartviewer.domains.shared.models.toDomain
import org.junit.Test
import kotlin.test.assertEquals

class ArtworkSummaryMapperTests {

    @Test
    fun `when mapping an ArtworkSummaryDTO, it will successfully turn into an ArtworkSummary class`() {
        val input = ArtworkSummaryResponse(
            id = 1,
            title = "My Symmary",
            author = "Will Chu",
            imageId = "12",
            link = "https://www.smth.co/api/1"
        )
        val expected = ArtworkSummary(
            id = 1,
            title = "My Symmary",
            author = "Will Chu",
            imageLink = "https://www.artic.edu/iiif/2/12/full/843,/0/default.jpg",
            artworkLink = "https://www.smth.co/api/1",
            isFavorite = false
        )

        val actual = input.toDomain()

        assertEquals(expected = expected, actual = actual)
    }

    @Test
    fun `when mapping an ArtworkSummaryDTO with null, it will successfully turn into an ArtworkSummary class`() {
        val input = ArtworkSummaryResponse(
            id = 1,
            title = "My Symmary",
            author = null,
            imageId = null,
            link = "https://www.smth.co/api/1"
        )
        val expected = ArtworkSummary(
            id = 1,
            title = "My Symmary",
            author = "Unknown",
            imageLink = null,
            artworkLink = "https://www.smth.co/api/1",
            isFavorite = false
        )

        val actual = input.toDomain()

        assertEquals(expected = expected, actual = actual)
    }
}