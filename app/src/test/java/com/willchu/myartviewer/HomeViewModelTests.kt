package com.willchu.myartviewer

import org.junit.Test
import junit.framework.TestCase.assertTrue
import junit.framework.TestCase.assertEquals

class HomeViewModelTests {

    @Test
    fun `when viewmodel is created, ScreenState is first set to loading`() {
        val viewModel = HomeViewModel()
        assertTrue(ScreenState.LOADING, viewModel.screenState)
    }

    @Test
    fun `when viewModel fetches artwork previews with internet, it returns a list of artwork previews`() {
        val viewModel = HomeViewmodel()
        viewModel.fetchArtworks()
        assertEquals(MockNetworkService.sampleArtworkPreviews, viewModel.artworkPreviews)
    }
}