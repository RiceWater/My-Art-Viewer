package com.willchu.myartviewer.domains.shared

import com.willchu.myartviewer.domains.shared.models.ArtworkSummaryListResponse
import com.willchu.myartviewer.domains.shared.models.ArtworkSummaryResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.*
import io.ktor.client.statement.HttpResponse
import io.ktor.http.HttpMethod
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

interface NetworkServiceProtocol {
    suspend fun fetchArtworkSummaries(page: Int, query: String): ArtworkSummaryListResponse
}

class NetworkService(val client: HttpClient): NetworkServiceProtocol {

    override suspend fun fetchArtworkSummaries(page: Int, query: String): ArtworkSummaryListResponse {
        return withContext(Dispatchers.IO) {
            val fields = "fields=id,title,artist_display,image_id,api_link"
            val response: HttpResponse = if (query == "") {
                client.request("artworks/search?q=$query&page=$page&$fields") {
                    method = HttpMethod.Get
                }
            } else {
                client.request("artworks?page=$page&$fields") {
                    method = HttpMethod.Get
                }
            }

            return@withContext response.body<ArtworkSummaryListResponse>()
        }
    }
}