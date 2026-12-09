package com.willchu.myartviewer.domains.shared

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.okhttp.OkHttpConfig
import io.ktor.client.engine.okhttp.OkHttpEngine
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.client.statement.HttpResponse
import io.ktor.http.HttpMethod
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

fun getImageUrl(imageId: String) = "https://www.artic.edu/iiif/2/${imageId}/full/843,/0/default.jpg"

interface NetworkServiceProtocol {
    suspend fun fetchArtWorkSummaries(page: Int)
}

class NetworkService: NetworkServiceProtocol {
    val client = HttpClient(OkHttpEngine(OkHttpConfig())) {
        engine {
            pipelining = true
        }
        install(ContentNegotiation) {
            json(Json {
                isLenient = true
                prettyPrint = true
            })
        }
    }
    override suspend  fun fetchArtWorkSummaries(page: Int) {
        val response: HttpResponse = client.request("https://api.artic.edu/api/v1/artworks/2895") {
            method = HttpMethod.Get
        }
        print(response)
    }
}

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
