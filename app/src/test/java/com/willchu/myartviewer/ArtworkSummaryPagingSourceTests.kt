package com.willchu.myartviewer

import androidx.paging.PagingConfig
import androidx.paging.PagingSource
import androidx.paging.testing.TestPager
import com.willchu.myartviewer.domains.home.ArtworkSummaryPagingSource
import com.willchu.myartviewer.domains.shared.NetworkServiceProtocol
import com.willchu.myartviewer.domains.shared.models.ArtworkSummaryListResponse
import com.willchu.myartviewer.domains.shared.models.ArtworkSummaryResponse
import com.willchu.myartviewer.domains.shared.models.toDomain
import kotlinx.coroutines.test.runTest
import org.junit.Test
import kotlin.test.assertEquals

class MockNetworkService: NetworkServiceProtocol {
    val sampleResponse = ArtworkSummaryListResponse(
        data = List(12) { index ->
            ArtworkSummaryResponse(
                id = index + 1,
                title = "String",
                author =  "String",
                imageId = "String",
                link = "String",
            )
        }
    )

    override suspend fun fetchArtworkSummaries(page: Int): ArtworkSummaryListResponse {
        return sampleResponse
    }
}

class ArtworkSummaryPagingSourceTests {
    @Test
    fun `fetching list of artwork summaries will be successful`() = runTest {
        val pagingSource = ArtworkSummaryPagingSource(networkService = MockNetworkService(), query = "")
        val pager = TestPager(
           config = PagingConfig(pageSize = 12),
            pagingSource = pagingSource
        )
        val result = pager.refresh() as PagingSource.LoadResult.Page
        assertEquals(MockNetworkService().sampleResponse.data.map { it.toDomain() }, result.data)
        assertEquals(null, result.prevKey)
        assertEquals(2, result.nextKey)
    }
}
