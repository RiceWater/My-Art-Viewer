package com.willchu.myartviewer.domains.home.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.paging.LoadState
import androidx.paging.PagingData
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.itemKey
import com.willchu.myartviewer.domains.shared.components.RetryButton
import com.willchu.myartviewer.domains.shared.models.ArtworkSummary
import kotlinx.coroutines.flow.flowOf

@Composable
fun ArtworkSummaryScrollView(
    artworkSummaryPagingItems: LazyPagingItems<ArtworkSummary>,
    modifier: Modifier = Modifier,
    onToggleFavorite: (ArtworkSummary) -> Unit,
) {
    LazyColumn(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(
            count = artworkSummaryPagingItems.itemCount,
            key = artworkSummaryPagingItems.itemKey { it.id },
            itemContent = { index ->
                val artworkSummary = artworkSummaryPagingItems[index]
                if (artworkSummary != null) {
                    ArtworkSummaryCardView(
                        artworkSummary = artworkSummary,
                        onToggleFavorite = { onToggleFavorite(artworkSummary) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(size = 8.dp))
                            .background(MaterialTheme.colorScheme.surfaceContainerLow)
                            .border(
                                width = 1.dp,
                                color = MaterialTheme.colorScheme.outlineVariant,
                                shape = RoundedCornerShape(size = 8.dp)
                            )
                    )
                } else {
                    Text("Placeholder")
                }
            }
        )
        if (artworkSummaryPagingItems.loadState.append is LoadState.Loading) {
            item {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(96.dp)
                ) {
                    CircularProgressIndicator()
                }
            }
        } else if (artworkSummaryPagingItems.loadState.append is LoadState.Error) {
            item {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(96.dp)
                ) {
                    RetryButton(onClick = { artworkSummaryPagingItems.retry() })
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ArtworkSummaryScrollViewPreview() {
    val sampleArtworkSummary = listOf(
        ArtworkSummary(
            id = 1,
            title = "My Title",
            author = "The Author Jr.",
            imageLink = null,
            artworkLink = "link.co",
            isFavorite = false
        ),
        ArtworkSummary(
            id = 2,
            title = "Second Title",
            author = "The Author Sr.",
            imageLink = null,
            artworkLink = "link.co",
            isFavorite = true
        )
    )
    val samplePagingFlow = flowOf(PagingData.from(sampleArtworkSummary))
    ArtworkSummaryScrollView(
        artworkSummaryPagingItems = samplePagingFlow.collectAsLazyPagingItems(),
        modifier = Modifier.fillMaxWidth()
    ) { }
}

