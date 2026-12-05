package com.willchu.myartviewer

import org.junit.Test
import org.junit.Assert.assertTrue
import org.junit.Assert.assertEquals
import com.willchu.myartviewer.domains.home.HomeViewModel
import com.willchu.myartviewer.domains.home.ScreenState
import java.net.URL

class HomeViewModelTests {

    @Test
    fun `when viewmodel is created, ScreenState is first set to loading`() {
        val viewModel = HomeViewModel()
        assertEquals(ScreenState.LOADING, viewModel.screenState)
    }

    @Test
    fun `when viewModel fetches artwork summaries with internet, it returns a list of artwork summaries`() {
        val viewModel = HomeViewModel()
        viewModel.fetchArtworks()
        assertEquals(MockNetworkService.sampleArtworkPreviews, viewModel.artworkPreviews)
    }
}