package com.willchu.myartviewer.domains.shared

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.*
import io.ktor.client.statement.HttpResponse
import io.ktor.http.HttpMethod
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

interface NetworkServiceProtocol {
    suspend fun fetchArtWorkSummaries(page: Int): ArtworkSummaryListResponse
    fun getImageUrl(imageId: String): String
}

class NetworkService(val client: HttpClient): NetworkServiceProtocol {
    var response: HttpResponse? = null
    val BASE_URL = "api.artic.edu/api/v1"

    override suspend fun fetchArtWorkSummaries(page: Int): ArtworkSummaryListResponse {
        val response: HttpResponse = client.request("artworks") {
            method = HttpMethod.Get
        }
        print(response.body<ArtworkSummaryListResponse>())
        return response.body<ArtworkSummaryListResponse>()
    }

    override fun getImageUrl(imageId: String) = "https://www.artic.edu/iiif/2/${imageId}/full/843,/0/default.jpg"
}


@Serializable
data class ArtworkSummaryListResponse(
    val data: List<ArtworkSummaryResponse>
)
@Serializable
data class ArtworkSummaryResponse(
    val data: ArtworkSummary
)

@Serializable
data class ArtworkSummary(
    val id: Int,
    val title: String,
    @SerialName("artist_display")
    val author: String,
    @SerialName("image_id")
    val imageId: String,
    @SerialName("api_link")
    val link: String,
)
