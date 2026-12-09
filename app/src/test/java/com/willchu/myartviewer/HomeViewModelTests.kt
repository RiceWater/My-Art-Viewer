package com.willchu.myartviewer

import org.junit.Test
import org.junit.Assert.assertTrue
import org.junit.Assert.assertEquals
import com.willchu.myartviewer.domains.home.HomeViewModel
import com.willchu.myartviewer.domains.shared.ScreenState

class HomeViewModelTests {

    @Test
    fun `when viewmodel is created, ScreenState is first set to loading`() {
        val viewModel = HomeViewModel()
        assertEquals(ScreenState.LOADING, viewModel.screenState)
    }

    @Test
    fun `when viewModel fetches artwork summaries with internet, it returns a list of artwork summaries`() {
        val viewModel = HomeViewModel()
        viewModel.fetchArtworkSummaries(page = 1)
//        assertEquals(MockNetworkService.sampleArtworkPreviews, viewModel.artworkPreviews)
    }
}