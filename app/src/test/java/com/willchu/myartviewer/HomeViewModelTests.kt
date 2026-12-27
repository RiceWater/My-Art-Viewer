package com.willchu.myartviewer

import androidx.paging.testing.asSnapshot
import org.junit.Test
import org.junit.Assert.assertEquals
import com.willchu.myartviewer.domains.home.HomeViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import com.willchu.myartviewer.domains.shared.NetworkRepositoryProtocol
import com.willchu.myartviewer.domains.shared.models.ArtworkSummary
import com.willchu.myartviewer.domains.shared.models.ArtworkSummaryResponse
import com.willchu.myartviewer.domains.shared.models.toDomain
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import org.junit.After
import org.junit.Before

class MockNetworkRepository: NetworkRepositoryProtocol {
    var sampleSummaries = List(12) { index ->
        ArtworkSummary(
            id = index + 1,
            title = "String",
            author =  "String",
            imageLink = "String",
            artworkLink = "String",
            isFavorite = false
        )
    }

    override suspend fun fetchArtWorkSummaries(page: Int): Flow<List<ArtworkSummary>> = flow {
        emit(sampleSummaries)
    }
}

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTests {

    @Before
    fun setup() {
        Dispatchers.setMain(StandardTestDispatcher(TestScope().testScheduler))
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `when viewModel favorites an artwork summary, the it's favoriteArtworkSummaryList have it`() =
        runTest {
            val mockNetworkRepository = MockNetworkRepository()
            val viewModel = HomeViewModel(networkService = MockNetworkService())
            advanceUntilIdle()
            viewModel.toggleFavorite(summary = mockNetworkRepository.sampleSummaries[0])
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
    fun `when viewModel receives query, it will return a list of artwork summaries based on query`() = runTest {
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
                        author =  "String $it",
                        imageId = "String $it",
                        link = "String $it",
                    ).toDomain()
                )
            }
        }
        assertEquals(expectedList, result)
    }
}