package com.willchu.myartviewer.details

import com.willchu.myartviewer.domains.details.ArtworkResponseMapperImpl
import com.willchu.myartviewer.domains.shared.models.Artwork
import com.willchu.myartviewer.domains.shared.models.ArtworkResponse
import org.junit.Test
import kotlin.test.assertEquals

class ArtworkResponseMapperTests {

    @Test
    fun `When mapping a response with long description, its domain equivalent's previewDescription will be shortened have proper values`() {
        val expectedArtwork = Artwork(
            id = 1,
            title = "Title",
            author = "Author",
            imageLink = "https://www.artic.edu/iiif/2/abcde-fghij/full/843,/0/default.jpg",
            previewDescription = "Wikis are powered by wiki software, also known as wiki engines. Being a form of content management system, these differ from other web-based systems such as blog...",
            description = "Wikis are powered by wiki software, also known as wiki engines. Being a form of content management system, these differ from other web-based systems such as blog software or static site generators in that the content is created without any defined owner or leader. Wikis have little inherent structure, allowing one to emerge according to the needs of the users",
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
            description = "Wikis are powered by wiki software, also known as wiki engines. Being a form of content management system, these differ from other web-based systems such as blog software or static site generators in that the content is created without any defined owner or leader. Wikis have little inherent structure, allowing one to emerge according to the needs of the users",
            date = "Today",
            medium = "Paint",
            dimensions = "Dimensions",
            origin = "Origin",
            department = "Department",
            credit = "Credit",
            isPublicDomain = false
        )
        val mapper = ArtworkResponseMapperImpl(parseHtmlToString = { it })
        val result = mapper.toDomain(response)
        assertEquals(expectedArtwork, result)
    }

    @Test
    fun `When mapping a response with complete fields, its domain equivalent will have proper values`() {
        val expectedArtwork = Artwork(
            id = 1,
            title = "Title",
            author = "Author",
            imageLink = "https://www.artic.edu/iiif/2/abcde-fghij/full/843,/0/default.jpg",
            previewDescription = "The description is short",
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
        val mapper = ArtworkResponseMapperImpl(parseHtmlToString = { it })
        val result = mapper.toDomain(response)
        assertEquals(expectedArtwork, result)
    }

    @Test
    fun `When mapping a response with null fields, its domain equivalent will have default values`() {
        val expectedArtwork = Artwork(
            id = 1,
            title = "Title",
            author = "Unknown",
            imageLink = null,
            previewDescription = "No description provided",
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
        val mapper = ArtworkResponseMapperImpl(parseHtmlToString = { it })
        val result = mapper.toDomain(response)
        assertEquals(expectedArtwork, result)
    }
}