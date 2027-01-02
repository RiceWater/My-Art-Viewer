package com.willchu.myartviewer.details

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
import org.junit.experimental.runners.Enclosed
import org.junit.runner.RunWith
import kotlin.test.assertEquals
import kotlin.test.assertFails

@RunWith(Enclosed::class)
class NetworkServiceTests {

    class FetchArtworkSummaries {
        val sampleJSONContent = """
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
        """.trimIndent()

        @Test
        fun `when service fetches artwork summaries with query, it uses the search path`() =
            runTest {
                val mockEngine = MockEngine { request ->
                    respond(
                        content = sampleJSONContent,
                        status = HttpStatusCode.OK,
                        headers = headersOf(HttpHeaders.ContentType, "application/json")
                    )
                }

                val networkService =
                    NetworkService(client = KtorClient.getClient(engine = mockEngine))
                networkService.fetchArtworkSummaries(page = 1, query = "String")
                val fields = "fields=id,title,artist_display,image_id,api_link"
                val expectedURL =
                    "https://api.artic.edu/api/v1/artworks/search?q=String&page=1&$fields"
                assertEquals(expectedURL, mockEngine.requestHistory[0].url.toString())
            }

        @Test
        fun `when service fetches artwork summaries without query, it uses the artworks path`() =
            runTest {
                val mockEngine = MockEngine { request ->
                    respond(
                        content = sampleJSONContent,
                        status = HttpStatusCode.OK,
                        headers = headersOf(HttpHeaders.ContentType, "application/json")
                    )
                }

                val networkService =
                    NetworkService(client = KtorClient.getClient(engine = mockEngine))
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
                        content = sampleJSONContent,
                        status = HttpStatusCode.OK,
                        headers = headersOf(HttpHeaders.ContentType, "application/json")
                    )
                }

                val networkService =
                    NetworkService(client = KtorClient.getClient(engine = mockEngine))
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

    class FetchArtwork {

        val sampleResponse = """
            {
                data: {
                    id: 1,
                    title: "Title",
                    artist_display: "Author",
                    image_id: "unique-identifier",
                    description: "Description",
                    date_display: "Date",
                    medium_display: "Medium used",
                    dimensions: "Dimensions",
                    place_of_origin: "Origin",
                    department_title: "Department",
                    credit_line: "Credit",
                    is_public_domain: false
                }
            }
        """.trimIndent()

        @Test
        fun `when service fetches artwork, it returns an ArtworkDataResponse`() = runTest {
            val engine = MockEngine { request ->
                respond(
                    content = sampleResponse,
                    status = HttpStatusCode.OK,
                    headers = headersOf(HttpHeaders.ContentType, "application/json")
                )
            }
            val networkService = NetworkService(client = KtorClient.getClient(engine))
            val result = networkService.fetchArtwork(id = 1)
            assertEquals(1, result.data.id)
        }

        @Test
        fun `when service fetches artwork for an id that does not exist, it throws an error`() =
            runTest {
                val engine = MockEngine { request ->
                    respondError(
                        status = HttpStatusCode.NotFound,
                        content = """
                        {
                            status: 404,
                            error: "Not found",
                            detail: "The item you requested cannot be found."
                        }
                    """.trimIndent(),
                        headers = headersOf(HttpHeaders.ContentType, "application/json")
                    )
                }
                val networkService = NetworkService(client = KtorClient.getClient(engine))
                assertFails {
                    networkService.fetchArtwork(id = 1)
                }
            }

        @Test
        fun `when service fetches artwork and fails, it throws an error`() = runTest {
            val engine = MockEngine { request ->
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
            val networkService = NetworkService(client = KtorClient.getClient(engine))
            assertFails {
                networkService.fetchArtwork(id = 1)
            }
        }
    }

}