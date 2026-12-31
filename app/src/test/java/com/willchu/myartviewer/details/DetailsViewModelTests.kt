package com.willchu.myartviewer.details

import com.willchu.myartviewer.MockNetworkRepositoryImpl
import com.willchu.myartviewer.domains.details.DetailsViewModel
import com.willchu.myartviewer.domains.details.ScreenState
import com.willchu.myartviewer.domains.shared.models.Artwork
import kotlinx.coroutines.test.runTest
import org.junit.Test
import kotlin.test.assertEquals

class DetailsViewModelTests {

    @Test
    fun `when instantiated, the initial screen state is loading`() {
        val viewModel = DetailsViewModel(networkRepositoryImpl = MockNetworkRepositoryImpl())
        assertEquals(ScreenState.LOADING, viewModel.screenState.value)
    }

    @Test
    fun `when fetchArtwork is called, the viewmodel's UiState is updated`() = runTest {
        val viewModel = DetailsViewModel(networkRepositoryImpl = MockNetworkRepositoryImpl())
        val id = 1
        viewModel.fetchArtwork(id = id)
        val expectedArtwork = Artwork(
            id = id,
            title = "String",
            author = "Author",
            imageLink = "https://www.artic.edu/iiif/2/unique-identifier/full/843,/0/default.jpg",
            description = "Description",
            date = "Date",
            medium = "Medium used",
            dimensions = "Dimensions",
            origin = "Origin",
            department = "Department",
            credit = "Credit",
            isPublicDomain = false
        )
        assertEquals(expectedArtwork, viewModel.uiStateFlow.value)
    }

    @Test
    fun `when fetchArtwork finishes, the screenstate turns to Not Loading`() = runTest {
        val viewModel = DetailsViewModel(networkRepositoryImpl = MockNetworkRepositoryImpl())
        val id = 1
        viewModel.fetchArtwork(id = id)
        assertEquals(ScreenState.NOTLOADING, viewModel.screenState.value)
    }
}