package com.willchu.myartviewer.details

import com.willchu.myartviewer.MockNetworkRepositoryImpl
import com.willchu.myartviewer.domains.details.DetailsUiState
import com.willchu.myartviewer.domains.details.DetailsViewModel
import com.willchu.myartviewer.domains.shared.models.Artwork
import kotlinx.coroutines.test.runTest
import org.junit.Test
import kotlin.test.assertEquals

class DetailsViewModelTests {

    @Test
    fun `when instantiated, the initial UiState is loading`() {
        val viewModel = DetailsViewModel(networkRepositoryImpl = MockNetworkRepositoryImpl())
        assertEquals(DetailsUiState.Loading, viewModel.uiStateFlow.value)
    }

    @Test
    fun `when fetchArtwork is called and finishes, the viewmodel's UiState is set to NotLoading with an artwork object`() =
        runTest {
            val viewModel = DetailsViewModel(networkRepositoryImpl = MockNetworkRepositoryImpl())
            val id = 1
            viewModel.fetchArtwork(id = id)
            val expectedArtwork = Artwork(
                id = id,
                title = "String",
                author = "Author",
                imageLink = "https://www.artic.edu/iiif/2/unique-identifier/full/843,/0/default.jpg",
                previewDescription = "Description",
                description = "Description",
                date = "Date",
                medium = "Medium used",
                dimensions = "Dimensions",
                origin = "Origin",
                department = "Department",
                credit = "Credit",
                isPublicDomain = false
            )
            val result = viewModel.uiStateFlow.value as DetailsUiState.NotLoading
            assertEquals(expectedArtwork, result.artwork)
        }
}