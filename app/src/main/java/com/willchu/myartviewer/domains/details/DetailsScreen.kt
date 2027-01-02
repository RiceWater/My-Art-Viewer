package com.willchu.myartviewer.domains.details

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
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
            val scrollState = rememberScrollState()
            val artwork = (uiState as DetailsUiState.NotLoading).artwork

            Column(
                verticalArrangement = Arrangement.spacedBy(0.dp),
                modifier = modifier
                    .verticalScroll(scrollState)
                    .background(Color.Green)
            ) {
                AsyncImage(
                    model = artwork.imageLink,
                    error = painterResource(R.drawable.wall_art),
                    contentDescription = artwork.title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.surfaceContainerHigh)
                )
                Column(
                    verticalArrangement = Arrangement.spacedBy(24.dp),
                    modifier = Modifier
                        .padding(horizontal = 16.dp, vertical = 24.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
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
                        Text(
                            artwork.title,
                            style = MaterialTheme.typography.displayLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            artwork.author,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            stringResource(R.string.about_this_work),
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            artwork.description,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    val gridDetails: List<Pair<String, String>> = buildList {
                        add(Pair(stringResource(R.string.date), artwork.date))
                        add(Pair(stringResource(R.string.medium), artwork.medium))
                        add(Pair(stringResource(R.string.dimensions), artwork.dimensions))
                        add(Pair(stringResource(R.string.origin), artwork.origin))
                        add(Pair(stringResource(R.string.department), artwork.department))
                        add(Pair(stringResource(R.string.credit), artwork.credit))
                    }
                    Column(
                        verticalArrangement = Arrangement.spacedBy((-1).dp),
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color.Gray)
                    ) {
                        gridDetails.forEach {
                            val modifier = when (it) {
                                gridDetails.first() -> {
                                    val cornerShape =
                                        RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp)
                                    Modifier
                                        .fillMaxWidth()
                                        .clip(cornerShape)
                                        .border(
                                            width = 1.dp,
                                            color = MaterialTheme.colorScheme.outlineVariant,
                                            shape = cornerShape
                                        )
                                        .padding(vertical = 8.dp, horizontal = 16.dp)


                                }

                                gridDetails.last() -> {
                                    val cornerShape =
                                        RoundedCornerShape(bottomStart = 8.dp, bottomEnd = 8.dp)
                                    Modifier
                                        .fillMaxWidth()
                                        .clip(cornerShape)
                                        .border(
                                            width = 1.dp,
                                            color = MaterialTheme.colorScheme.outlineVariant,
                                            shape = cornerShape
                                        )
                                        .padding(vertical = 8.dp, horizontal = 16.dp)

                                }

                                else -> {
                                    Modifier
                                        .fillMaxWidth()
                                        .border(
                                            width = 1.dp,
                                            color = MaterialTheme.colorScheme.outlineVariant
                                        )
                                        .padding(vertical = 8.dp, horizontal = 16.dp)
                                }
                            }
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(16.dp),
                                modifier = modifier
                            ) {
                                Text(
                                    it.first,
                                    style = MaterialTheme.typography.labelLarge,
                                    modifier = Modifier.fillMaxWidth(0.3f)
                                )
                                Text(
                                    it.second,
                                    style = MaterialTheme.typography.labelMedium,
                                )
                            }
                        }
                    }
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