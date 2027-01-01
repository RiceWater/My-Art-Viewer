package com.willchu.myartviewer.domains.details

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Grid
import androidx.compose.foundation.layout.GridTrackSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage
import com.willchu.myartviewer.R
import com.willchu.myartviewer.domains.details.components.DisplayChip
import com.willchu.myartviewer.domains.shared.components.CenteredLoadingView
import com.willchu.myartviewer.domains.shared.components.NoInternetView
import com.willchu.myartviewer.ui.theme.MyArtViewerTheme


@Composable
fun DetailsScreen(
    artworkId: Int,
    modifier: Modifier = Modifier,
    viewModel: DetailsViewModel = viewModel()
) {
    val uiState by viewModel.uiStateFlow.collectAsState()
    LaunchedEffect(artworkId) {
        viewModel.fetchArtwork(id = artworkId)
    }
    when (uiState) {
        DetailsUiState.Loading -> {
            CenteredLoadingView(modifier = Modifier.fillMaxSize())
        }

        DetailsUiState.Error -> {
            NoInternetView(onClick = { viewModel.fetchArtwork(id = artworkId) })
        }

        else -> {
            Column(
                verticalArrangement = Arrangement.spacedBy(24.dp),
                modifier = modifier
            ) {
                val artwork = (uiState as DetailsUiState.NotLoading).artwork
                AsyncImage(
                    model = artwork.imageLink,
                    error = painterResource(R.drawable.wall_art),
                    contentDescription = artwork.title
                )
                Row(modifier = Modifier.fillMaxWidth()) {
                    DisplayChip(
                        artwork.medium,
                        modifier = Modifier
                            .border(
                                width = 1.dp,
                                color = MaterialTheme.colorScheme.outline,
                                shape = RoundedCornerShape(size = 8.dp)
                            )
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                    if (artwork.isPublicDomain) {
                        DisplayChip(
                            text = stringResource(R.string.public_domain),
                            resourceId = R.drawable.globe,
                            modifier = Modifier
                                .clip(RoundedCornerShape(size = 8.dp))
                                .background(MaterialTheme.colorScheme.secondaryContainer)
                                .padding(horizontal = 16.dp, vertical = 8.dp)
                        )
                    }
                }
                Text(artwork.title)
                Text(artwork.author)
                Column {
                    Text(stringResource(R.string.about_this_work))
                    Text(artwork.description)
                }

                Grid(
                    config = {
                        column(0.3f)
                        column(0.7f)
                        repeat(6) {
                            row(GridTrackSize.Auto)
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Date")
                    Text(artwork.date)
                    Text("Medium")
                    Text(artwork.medium)
                    Text("Dimensions")
                    Text(artwork.dimensions)
                    Text("Origin")
                    Text(artwork.origin)
                    Text("Department")
                    Text(artwork.department)
                    Text("Credit")
                    Text(artwork.credit)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DetailsScreenPreview() {
    MyArtViewerTheme {
        DetailsScreen(artworkId = 1)
    }
}