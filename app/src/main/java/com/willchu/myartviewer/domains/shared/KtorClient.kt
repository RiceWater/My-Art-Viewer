package com.willchu.myartviewer.domains.shared

import io.ktor.client.HttpClient
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.okhttp.OkHttpConfig
import io.ktor.client.engine.okhttp.OkHttpEngine
import io.ktor.client.plugins.DefaultRequest
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.http.URLProtocol
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

object KtorClient {
    fun getClient(engine: HttpClientEngine = OkHttpEngine(OkHttpConfig())): HttpClient =
        HttpClient(engine = engine) {
            expectSuccess = true
            engine {
                pipelining = true
            }

            install(plugin = ContentNegotiation) {
                json(json = Json {
                    prettyPrint = true
                    isLenient = true
                    ignoreUnknownKeys = true
                })
            }

            install(plugin = DefaultRequest) {
                url {
                    host = "api.artic.edu/api/v1"
                    protocol = URLProtocol.HTTPS
                }
            }
        }
}