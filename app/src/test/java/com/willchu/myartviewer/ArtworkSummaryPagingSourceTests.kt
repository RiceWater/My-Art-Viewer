package com.willchu.myartviewer

import androidx.paging.PagingConfig
import androidx.paging.PagingSource.LoadResult
import androidx.paging.testing.TestPager
import com.willchu.myartviewer.domains.home.ArtworkSummaryPagingSource
import com.willchu.myartviewer.domains.shared.NetworkServiceProtocol
import com.willchu.myartviewer.domains.shared.models.ArtworkSummary
import com.willchu.myartviewer.domains.shared.models.ArtworkSummaryListResponse
import com.willchu.myartviewer.domains.shared.models.ArtworkSummaryResponse
import com.willchu.myartviewer.domains.shared.models.toDomain
import kotlinx.coroutines.test.runTest
import okio.IOException
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class MockNetworkService(
    val pageLimit: Int? = null,
    val error: Pair<Int, IOException>? = null
) : NetworkServiceProtocol {
    override suspend fun fetchArtworkSummaries(
        page: Int,
        query: String
    ): ArtworkSummaryListResponse {
        error?.let {
            if (it.first == page) {
                throw it.second
            }
        }

        val currentItems = 12 * (page - 1)
        return if (pageLimit != null && page > pageLimit) {
            ArtworkSummaryListResponse(data = listOf())
        } else {
            val list = List(12) { index ->
                val id = index + 1 + currentItems
                ArtworkSummaryResponse(
                    id = id,
                    title = "String $id",
                    author = "String $id",
                    imageId = "String $id",
                    link = "String $id",
                )
            }
            if (query.isEmpty()) {
                ArtworkSummaryListResponse(data = list)
            } else {
                ArtworkSummaryListResponse(
                    data = list
                        .filter {
                            val isInTitle = it.title.contains(query)
                            if (it.author != null) {
                                isInTitle || it.author.contains(query)
                            } else {
                                isInTitle
                            }
                        }
                )
            }
        }
    }
}

class ArtworkSummaryPagingSourceTests {
    @Test
    fun `when fetching initial list of artwork summaries, it will be successful`() = runTest {
        val mockNetworkService = MockNetworkService()
        val pagingSource =
            ArtworkSummaryPagingSource(networkService = mockNetworkService, query = "")
        val pager = TestPager(
            config = PagingConfig(pageSize = 12),
            pagingSource = pagingSource
        )
        val result = assertIs<LoadResult.Page<Int, ArtworkSummary>>(pager.refresh())
        val expectedResultData = mockNetworkService.fetchArtworkSummaries(page = 1, query = "")
            .data.map { it.toDomain() }
        assertEquals(expectedResultData, result.data)
        assertEquals(null, result.prevKey)
        assertEquals(2, result.nextKey)
    }

    @Test
    fun `when fetching multiple lists of artwork summaries, it will be successful`() = runTest {
        val expectedMockNetworkService = MockNetworkService()
        val pagingSource =
            ArtworkSummaryPagingSource(networkService = MockNetworkService(), query = "")
        val pager = TestPager(
            config = PagingConfig(pageSize = 12),
            pagingSource = pagingSource
        )

        for (page in 1..3) {
            val fetchResult = if (page == 1) {
                pager.refresh() as LoadResult.Page
            } else {
                pager.append() as LoadResult.Page
            }
            val fetchExpectedList =
                expectedMockNetworkService.fetchArtworkSummaries(page = page, query = "")
                    .data
                    .map { it.toDomain() }
            val expectedPrevKey = if (page == 1) null else page - 1

            assertEquals(expected = page + 1, actual = fetchResult.nextKey)
            assertEquals(expected = expectedPrevKey, actual = fetchResult.prevKey)
            assertEquals(expected = fetchExpectedList, actual = fetchResult.data)
        }
    }

    @Test
    fun `when reaching end of fetchable list, the last fetch will return an empty list with proper keys`() =
        runTest {
            val mockNetworkService = MockNetworkService(pageLimit = 2)
            val pagingSource =
                ArtworkSummaryPagingSource(networkService = mockNetworkService, query = "")
            val pager = TestPager(
                config = PagingConfig(pageSize = 12),
                pagingSource = pagingSource
            )

            val result = with(pager) {
                refresh()
                append()
                append()
            } as LoadResult.Page

            val expectedList = mockNetworkService.fetchArtworkSummaries(page = 3, query = "")
                .data
                .map { it.toDomain() }

            assertEquals(expected = expectedList, actual = result.data)
            assertEquals(expected = null, actual = result.nextKey)
            assertEquals(expected = 2, actual = result.prevKey)
        }

    @Test
    fun `when fetching and an error occurs, the pagingSource will return error`() = runTest {
        val expectedException = IOException("No Internet")
        val pagingSource = ArtworkSummaryPagingSource(
            networkService = MockNetworkService(
                error = Pair(
                    1,
                    expectedException
                )
            ), query = ""
        )
        val pager = TestPager(
            config = PagingConfig(pageSize = 12),
            pagingSource = pagingSource
        )

        val pagerResult = pager.refresh() as LoadResult.Error
        assertEquals(expectedException, pagerResult.throwable)
    }

    @Test
    fun `when appended and an error occurs, the pagingSource will return error`() = runTest {
        val expectedException = IOException("No Internet")
        val pagingSource = ArtworkSummaryPagingSource(
            networkService = MockNetworkService(
                error = Pair(
                    2,
                    expectedException
                )
            ), query = ""
        )
        val pager = TestPager(
            config = PagingConfig(pageSize = 12),
            pagingSource = pagingSource
        )

        pager.refresh()

        val pagerResult = pager.append() as LoadResult.Error
        assertEquals(expectedException, pagerResult.throwable)
    }

    @Test
    fun `when getting the refreshKey from a pager with more than 1 paged data, the expected key will return`() =
        runTest {
            val pagingSource =
                ArtworkSummaryPagingSource(networkService = MockNetworkService(), query = "")
            val pager = TestPager(
                pagingSource = pagingSource,
                config = PagingConfig(pageSize = 12)
            )
            pager.refresh()
            pager.append()
            val actualPagingState = pager.getPagingState(anchorPosition = 18)
            val actualKey = pagingSource.getRefreshKey(actualPagingState)
            assertEquals(2, actualKey)
        }

    @Test
    fun `when getting the refreshKey from a pager with 1 paged data, the expected key will return`() =
        runTest {
            val pagingSource =
                ArtworkSummaryPagingSource(networkService = MockNetworkService(), query = "")
            val pager = TestPager(
                pagingSource = pagingSource,
                config = PagingConfig(pageSize = 12)
            )
            pager.refresh()

            val actualPagingState = pager.getPagingState(anchorPosition = 11)
            val actualKey = pagingSource.getRefreshKey(actualPagingState)
            assertEquals(1, actualKey)
        }
}
