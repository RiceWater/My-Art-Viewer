package com.willchu.myartviewer

import org.junit.Test
import org.junit.Assert.assertEquals
import com.willchu.myartviewer.domains.home.HomeViewModel
import com.willchu.myartviewer.domains.shared.ScreenState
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
            val viewModel = HomeViewModel(networkRepository = mockNetworkRepository)
            advanceUntilIdle()
            viewModel.toggleFavorite(summary = mockNetworkRepository.sampleSummaries[0])
            assertEquals(1, viewModel.favoriteArtworkSummaryList.value.count())
        }

    @Test
    fun `when viewModel receives query, it will update its query field`() {
        val viewModel = HomeViewModel(networkRepository = MockNetworkRepository())
        val query = "Mona Lisa"
        viewModel.updateQuery(query = query)
        assertEquals(query, viewModel.query.value)
    }
}