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
    fun `when viewmodel is created, ScreenState is first set to loading`() {
        val viewModel = HomeViewModel(networkRepository = MockNetworkRepository())
        assertEquals(ScreenState.LOADING, viewModel.screenState)
    }

    @Test
    fun `when viewModel fetches artwork summaries successfully, it returns a list of artwork summaries`() =
        runTest {
            val viewModel = HomeViewModel(networkRepository = MockNetworkRepository())
            advanceUntilIdle()
            assertEquals(12, viewModel.artworkSummaryList.value.count())
        }

    @Test
    fun `when viewModel fetches artwork summaries successfully, ScreenState is set to complete`() =
        runTest {
            val viewModel = HomeViewModel(networkRepository = MockNetworkRepository())
            advanceUntilIdle()
            assertEquals(ScreenState.COMPLETE, viewModel.screenState)
        }

    @Test
    fun `when viewModel favorites an artwork summary, the viewmodel's favoriteArtworkSummaryList have it`() =
        runTest {
            val mockNetworkRepository = MockNetworkRepository()
            val viewModel = HomeViewModel(networkRepository = mockNetworkRepository)
            advanceUntilIdle()
            viewModel.toggleFavorite(summary = mockNetworkRepository.sampleSummaries[0])
            assertEquals(1, viewModel.favoriteArtworkSummaryList.value.count())
        }

    @Test
    fun `when viewModel fetches another page of artwork summaries, the list grows`() = runTest {
        val viewModel = HomeViewModel(networkRepository = MockNetworkRepository())
        advanceUntilIdle()
        viewModel.fetchArtworkSummaries(page = 2)
        advanceUntilIdle()
        assertEquals(24, viewModel.artworkSummaryList.value.count())
    }
}