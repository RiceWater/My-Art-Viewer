package com.willchu.myartviewer

import androidx.paging.PagingConfig
import androidx.paging.PagingSource
import androidx.paging.testing.TestPager
import com.willchu.myartviewer.domains.home.ArtworkSummaryPagingSource
import com.willchu.myartviewer.domains.shared.NetworkServiceProtocol
import com.willchu.myartviewer.domains.shared.models.ArtworkSummary
import com.willchu.myartviewer.domains.shared.models.ArtworkSummaryListResponse
import com.willchu.myartviewer.domains.shared.models.ArtworkSummaryResponse
import com.willchu.myartviewer.domains.shared.models.toDomain
import kotlinx.coroutines.test.runTest
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class MockNetworkService: NetworkServiceProtocol {
    override suspend fun fetchArtworkSummaries(page: Int): ArtworkSummaryListResponse {
        val currentItems = 12 * (page - 1)
        return ArtworkSummaryListResponse(
            data = List(12) { index ->
                ArtworkSummaryResponse(
                    id = index + 1 + currentItems,
                    title = "String",
                    author =  "String",
                    imageId = "String",
                    link = "String",
                )
            }
        )
    }
}

class ArtworkSummaryPagingSourceTests {
    @Test
    fun `when fetching initial list of artwork summaries, it will be successful`() = runTest {
        val mockNetworkService = MockNetworkService()
        val pagingSource = ArtworkSummaryPagingSource(networkService = mockNetworkService, query = "")
        val pager = TestPager(
            config = PagingConfig(pageSize = 12),
            pagingSource = pagingSource
        )
        val result = assertIs<PagingSource.LoadResult.Page<Int, ArtworkSummary>>(pager.refresh())
        val expectedResultData = mockNetworkService.fetchArtworkSummaries(page = 1)
            .data.map { it.toDomain() }
        assertEquals(expectedResultData, result.data)
        assertEquals(null, result.prevKey)
        assertEquals(2, result.nextKey)
    }
}
