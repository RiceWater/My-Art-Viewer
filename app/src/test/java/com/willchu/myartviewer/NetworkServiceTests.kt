package com.willchu.myartviewer

import com.willchu.myartviewer.domains.shared.KtorClient
import com.willchu.myartviewer.domains.shared.NetworkService
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import io.ktor.client.engine.mock.respondError
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.headersOf
import kotlinx.coroutines.test.runTest
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertFails

class NetworkServiceTests {

    @Test
    fun `when service fetches artwork summaries with query, it uses the search path`() =
        runTest {
            val mockEngine = MockEngine { request ->
                respond(
                    content = """
                        {
                            data: [
                                {
                                    id: 1,
                                    title: "String",
                                    artist_display: "display" ,
                                    image_id: "image",
                                    api_link: "String"
                                }
                            ] 
                        }
                    """.trimIndent(),
                    status = HttpStatusCode.OK,
                    headers = headersOf(HttpHeaders.ContentType, "application/json")
                )
            }

            val networkService = NetworkService(client = KtorClient.getClient(engine = mockEngine))
            networkService.fetchArtworkSummaries(page = 1, query = "String")
            val fields = "fields=id,title,artist_display,image_id,api_link"
            val expectedURL = "https://api.artic.edu/api/v1/artworks/search?q=String&page=1&$fields"
            assertEquals(expectedURL, mockEngine.requestHistory[0].url.toString())
        }

    @Test
    fun `when service fetches artwork summaries without query, it uses the artworks path`() =
        runTest {
            val mockEngine = MockEngine { request ->
                respond(
                    content = """
                        {
                            data: [
                                {
                                    id: 1,
                                    title: "String",
                                    artist_display: "display" ,
                                    image_id: "image",
                                    api_link: "String"
                                }
                            ] 
                        }
                    """.trimIndent(),
                    status = HttpStatusCode.OK,
                    headers = headersOf(HttpHeaders.ContentType, "application/json")
                )
            }

            val networkService = NetworkService(client = KtorClient.getClient(engine = mockEngine))
            networkService.fetchArtworkSummaries(page = 1, query = "")
            val fields = "fields=id,title,artist_display,image_id,api_link"
            val expectedURL = "https://api.artic.edu/api/v1/artworks?page=1&$fields"
            assertEquals(expectedURL, mockEngine.requestHistory[0].url.toString())
        }

    @Test
    fun `when service fetches artwork summaries, it returns an ArtworkSummaryListResponse`() =
        runTest {
            val mockEngine = MockEngine { request ->
                respond(
                    content = """
                        {
                            data: [
                                {
                                    id: 1,
                                    title: "String",
                                    artist_display: "display" ,
                                    image_id: "image",
                                    api_link: "String"
                                }
                            ] 
                        }
                    """.trimIndent(),
                    status = HttpStatusCode.OK,
                    headers = headersOf(HttpHeaders.ContentType, "application/json")
                )
            }

            val networkService = NetworkService(client = KtorClient.getClient(engine = mockEngine))
            val result = networkService.fetchArtworkSummaries(page = 1, query = "")
            assertEquals(1, result.data.count())
        }

    @Test
    fun `when service fetches artwork summaries and fails, an error is thrown`() = runTest {
        val mockEngine = MockEngine { request ->
            respondError(
                status = HttpStatusCode.BadGateway,
                content = """
                    {
                        error: "bad gateway"
                    }
                """.trimIndent(),
                headers = headersOf(HttpHeaders.ContentType, "application/json")
            )
        }

        val networkService = NetworkService(client = KtorClient.getClient(engine = mockEngine))
        assertFails(block = { networkService.fetchArtworkSummaries(page = 1, query = "") })
    }
}