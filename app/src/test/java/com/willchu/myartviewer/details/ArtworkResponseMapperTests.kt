package com.willchu.myartviewer.details

import com.willchu.myartviewer.domains.shared.models.Artwork
import com.willchu.myartviewer.domains.shared.models.ArtworkResponse
import com.willchu.myartviewer.domains.shared.models.toDomain
import org.junit.Test
import kotlin.test.assertEquals

class ArtworkResponseMapperTests {

    @Test
    fun `When mapping a response with complete fields, its domain equivalent will have proper values`() {
        val expectedArtwork = Artwork(
            id = 1,
            title = "Title",
            author = "Author",
            imageLink = "https://www.artic.edu/iiif/2/abcde-fghij/full/843,/0/default.jpg",
            description = "The description is short",
            date = "Today",
            medium = "Paint",
            dimensions = "Dimensions",
            origin = "Origin",
            department = "Department",
            credit = "Credit",
            isPublicDomain = false
        )
        val response = ArtworkResponse(
            id = 1,
            title = "Title",
            author = "Author",
            imageId = "abcde-fghij",
            description = "The description is short",
            date = "Today",
            medium = "Paint",
            dimensions = "Dimensions",
            origin = "Origin",
            department = "Department",
            credit = "Credit",
            isPublicDomain = false
        )
        val result = response.toDomain()
        assertEquals(expectedArtwork, result)
    }

    @Test
    fun `When mapping a response with null fields, its domain equivalent will have default values`() {
        val expectedArtwork = Artwork(
            id = 1,
            title = "Title",
            author = "Unknown",
            imageLink = null,
            description = "No description provided",
            date = "Today",
            medium = "Paint",
            dimensions = "Dimensions",
            origin = "Origin",
            department = "Department",
            credit = "Credit",
            isPublicDomain = false
        )
        val response = ArtworkResponse(
            id = 1,
            title = "Title",
            author = null,
            imageId = null,
            description = null,
            date = "Today",
            medium = "Paint",
            dimensions = "Dimensions",
            origin = "Origin",
            department = "Department",
            credit = "Credit",
            isPublicDomain = false
        )
        val result = response.toDomain()
        assertEquals(expectedArtwork, result)
    }
}