package com.willchu.myartviewer

import com.willchu.myartviewer.domains.shared.models.Artwork
import com.willchu.myartviewer.domains.shared.models.ArtworkResponse
import org.junit.Test
import kotlin.math.exp
import kotlin.test.assertEquals

class DetailsViewModelTests {

    @Test
    fun `when instantiated, the initial screen state is loading`() {
        val viewModel = DetailsViewModel(networkService = MockNetworkService())
        assertEquals(ScreenState.LOADING, viewModel.screenState)
    }

    @Test
    fun `when fetchArtwork is called, the viewmodel's UiState is updated`() {
        val viewModel = DetailsViewModel(networkService = MockNetworkService())
        val id = 1
        viewModel.fetchArtwork(id = id)

        val expectedArtwork = Artwork(
            id = id,
            title = "String",
            author = "Author",
            imageLink = "https://www.artic.edu/iiif/2/1/full/843,/0/default.jpg",
            description = "Description",
            date = "Date",
            medium = "Medium used",
            dimensions = "Dimensions",
            origin = "Origin",
            department = "Department",
            credit = "Credit",
            isPublicDomain = false
        )
        assertEquals(expectedArtwork, viewModel.artwork)
    }

    @Test
    fun `when fetchArtwork is called, the screenstate turns to Not Loading`() {
        val viewModel = DetailsViewModel(networkService = MockNetworkService())
        val id = 1
        viewModel.fetchArtwork(id = id)

        assertEquals(ScreenState.NOTLOADING, viewModel.screenState)
    }
}