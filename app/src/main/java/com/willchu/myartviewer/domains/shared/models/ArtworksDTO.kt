package com.willchu.myartviewer.domains.shared.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ArtworkSummaryListResponse(
    val data: List<ArtworkSummaryResponse>
)

@Serializable
data class ArtworkSummaryDataResponse(
    val data: ArtworkSummaryResponse
)

@Serializable
data class ArtworkSummaryResponse(
    val id: Int,
    val title: String,
    @SerialName("artist_display")
    val author: String?,
    @SerialName("image_id")
    val imageId: String?,
    @SerialName("api_link")
    val link: String,
)

fun ArtworkSummaryResponse.toDomain(): ArtworkSummary = ArtworkSummary(
    id = id,
    title = title,
    author = author ?: "Unknown",
    imageLink = if (imageId == null) null else "https://www.artic.edu/iiif/2/$imageId/full/843,/0/default.jpg",
    artworkLink = link,
    isFavorite = false
)

data class ArtworkResponse(
    val id: Int,
    val title: String,
    @SerialName("artist_display")
    val author: String?,
    @SerialName("image_id")
    val imageId: String?,
    val description: String?,
    @SerialName("date_display")
    val date: String,
    @SerialName("medium_display")
    val medium: String,
    val dimensions: String,
    @SerialName("place_of_origin")
    val origin: String,
    @SerialName("department_title")
    val department: String,
    @SerialName("credit_line")
    val credit: String,
    @SerialName("is_public_domain")
    val isPublicDomain: Boolean
)

fun ArtworkResponse.toDomain() = Artwork(
    id = id,
    title = title,
    author = author ?: "Unknown",
    imageLink = if (imageId == null) null else "https://www.artic.edu/iiif/2/$imageId/full/843,/0/default.jpg",
    description = description ?: "No description provided",
    date = date,
    medium = medium,
    dimensions = dimensions,
    origin = origin,
    department = department,
    credit = credit,
    isPublicDomain = isPublicDomain
)