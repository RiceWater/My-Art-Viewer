package com.willchu.myartviewer.domains.details

import androidx.core.text.HtmlCompat
import com.willchu.myartviewer.domains.shared.models.Artwork
import com.willchu.myartviewer.domains.shared.models.ArtworkResponse

interface ArtworkResponseMapper {
    val parseHtmlToString: (String) -> String
    fun toDomain(response: ArtworkResponse): Artwork
}

class ArtworkResponseMapperImpl(
    override val parseHtmlToString: (String) -> String = {
        HtmlCompat.fromHtml(it, HtmlCompat.FROM_HTML_MODE_COMPACT).toString()
    }
) : ArtworkResponseMapper {
    override fun toDomain(response: ArtworkResponse): Artwork {
        val preview = if (response.description == null) {
            "No description provided"
        } else {
            val words = parseHtmlToString(response.description).trim().split(" ")
            val wordCount = words.count()
            if (wordCount <= 26) {
                response.description
            } else {
                words.slice(0..26).joinToString(" ") + "..."
            }
        }

        return Artwork(
            id = response.id,
            title = response.title,
            author = response.author ?: "Unknown",
            imageLink = if (response.imageId == null) null else "https://www.artic.edu/iiif/2/${response.imageId}/full/843,/0/default.jpg",
            previewDescription = preview,
            description = response.description ?: "No description provided",
            date = response.date,
            medium = response.medium,
            dimensions = response.dimensions,
            origin = response.origin,
            department = response.department,
            credit = response.credit,
            isPublicDomain = response.isPublicDomain
        )
    }
}