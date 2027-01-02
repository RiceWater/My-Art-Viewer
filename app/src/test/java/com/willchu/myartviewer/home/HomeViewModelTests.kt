package com.willchu.myartviewer.home

import androidx.paging.testing.asSnapshot
import com.willchu.myartviewer.MockNetworkService
import com.willchu.myartviewer.domains.home.HomeViewModel
import com.willchu.myartviewer.domains.shared.models.ArtworkSummary
import com.willchu.myartviewer.domains.shared.models.ArtworkSummaryResponse
import com.willchu.myartviewer.domains.shared.models.toDomain
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class HomeViewModelTests {

    @Test
    fun `when viewModel favorites an artwork summary, the it's favoriteArtworkSummaryList have it`() =
        runTest {
            val viewModel = HomeViewModel(networkService = MockNetworkService())
            viewModel.toggleFavorite(
                summary = ArtworkSummary(
                    id = 1,
                    title = "String",
                    author = "String",
                    imageLink = "String",
                    artworkLink = "String",
                    isFavorite = false
                )
            )
            assertEquals(1, viewModel.favoriteArtworkSummaryList.value.count())
        }

    @Test
    fun `when viewModel receives query, it will update its query field`() {
        val viewModel = HomeViewModel(networkService = MockNetworkService())
        val query = "Mona Lisa"
        viewModel.updateQuery(query = query)
        assertEquals(query, viewModel.query.value)
    }

    @Test
    fun `when viewModel receives query, it will return a list of artwork summaries based on query`() =
        runTest {
            val viewModel = HomeViewModel(networkService = MockNetworkService())
            val query = "String 1"
            viewModel.updateQuery(query = query)
            val result = viewModel.artworkSummaryPagingData.asSnapshot()
            val expectedList = buildList {
                val ids = listOf(1) + (10..19)
                ids.forEach {
                    add(
                        ArtworkSummaryResponse(
                            id = it,
                            title = "String $it",
                            author = "String $it",
                            imageId = "String $it",
                            link = "String $it",
                        ).toDomain()
                    )
                }
            }
            assertEquals(expectedList, result)
        }
}