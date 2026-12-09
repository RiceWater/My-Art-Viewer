package com.willchu.myartviewer.domains.shared

import com.willchu.myartviewer.domains.shared.models.ArtworkSummaryListResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.*
import io.ktor.client.statement.HttpResponse
import io.ktor.http.HttpMethod
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

interface NetworkServiceProtocol {
    suspend fun fetchArtWorkSummaries(page: Int): ArtworkSummaryListResponse
    fun getImageUrl(imageId: String): String
}

class NetworkService(val client: HttpClient): NetworkServiceProtocol {
    var response: HttpResponse? = null
    val BASE_URL = "api.artic.edu/api/v1"

    override suspend fun fetchArtWorkSummaries(page: Int): ArtworkSummaryListResponse {
        withContext(Dispatchers.IO) {
            val response: HttpResponse = client.request("artworks") {
                method = HttpMethod.Get
            }
            return@withContext response.body<ArtworkSummaryListResponse>()
        }
        // TODO: continue here
    }

    override fun getImageUrl(imageId: String) = "https://www.artic.edu/iiif/2/${imageId}/full/843,/0/default.jpg"
}
