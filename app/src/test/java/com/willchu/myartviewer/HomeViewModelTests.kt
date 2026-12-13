package com.willchu.myartviewer

import org.junit.Test
import org.junit.Assert.assertEquals
import com.willchu.myartviewer.domains.home.HomeViewModel
import com.willchu.myartviewer.domains.shared.MockNetworkRepository
import com.willchu.myartviewer.domains.shared.ScreenState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before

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
    fun `when viewModel updates an artwork summary favorite, the artwork's favorite status will toggle`() =
        runTest {
            val viewModel = HomeViewModel(networkRepository = MockNetworkRepository())
            advanceUntilIdle()
            viewModel.toggleFavorite(id = 1)
            assertEquals(true, viewModel.artworkSummaryList.value[0].isFavorite)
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