package com.willchu.myartviewer

import org.junit.Test
import org.junit.Assert.assertEquals
import com.willchu.myartviewer.domains.home.HomeViewModel
import com.willchu.myartviewer.domains.shared.ScreenState
import kotlinx.coroutines.DelicateCoroutinesApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.newSingleThreadContext
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
class HomeViewModelTests {

    @OptIn(ExperimentalCoroutinesApi::class, DelicateCoroutinesApi::class)
    private val mainThreadSurrogate = newSingleThreadContext("UI Thread")

    @OptIn(ExperimentalCoroutinesApi::class)
    @Before
    fun setup() {
        Dispatchers.setMain(mainThreadSurrogate)
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @After
    fun tearDown() {
        Dispatchers.resetMain()
        mainThreadSurrogate.close()
    }

    @Test
    fun `when viewmodel is created, ScreenState is first set to loading`() {
        val viewModel = HomeViewModel()
        assertEquals(ScreenState.LOADING, viewModel.screenState)
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun `when viewModel fetches artwork summaries with internet, it returns a list of artwork summaries`() =
        runBlocking {
            val viewModel = HomeViewModel()
            viewModel.fetchArtworkSummaries(page = 1)
            assertEquals(12, viewModel.artworkSummaryDTOList.count())
        }
}