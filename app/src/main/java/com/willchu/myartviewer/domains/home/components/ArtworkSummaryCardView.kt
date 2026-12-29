package com.willchu.myartviewer.domains.home.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconToggleButton
import androidx.compose.material3.IconToggleButtonColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.willchu.myartviewer.R
import com.willchu.myartviewer.domains.shared.models.ArtworkSummary
import com.willchu.myartviewer.ui.theme.MyArtViewerTheme

@Composable
fun ArtworkSummaryCardView(
    artworkSummary: ArtworkSummary,
    modifier: Modifier = Modifier,
    onToggleFavorite: () -> Unit,
) {
    Column(
        modifier = modifier
    ) {
        Box {
            val iconResource =
                if (!artworkSummary.isFavorite) R.drawable.favorite else R.drawable.favorite_filled
            AsyncImage(
                model = artworkSummary.imageLink,
                contentDescription = null,
                error = painterResource(R.drawable.wall_art),
                modifier = Modifier
                    .fillMaxWidth()
                    .size(width = 250.dp, height = 250.dp)
            )
            val isChecked = artworkSummary.isFavorite

            IconToggleButton(
                checked = isChecked,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .size(40.dp)
                    .windowInsetsPadding(
                        insets = WindowInsets(right = 8.dp, top = 8.dp)
                    ),
                onCheckedChange = { onToggleFavorite() },
                content = {
                    Icon(
                        painter = painterResource(iconResource),
                        contentDescription = stringResource(R.string.heart_icon),
                        modifier = Modifier.size(20.dp)
                    )
                },
                colors = IconToggleButtonColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    disabledContainerColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    disabledContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    checkedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                    checkedContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
        Column(
            verticalArrangement = Arrangement.spacedBy(4.dp),
            modifier = Modifier
                .padding(16.dp)
        ) {
            Text(
                text = artworkSummary.title,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = artworkSummary.author,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ArtworkSummaryCardViewPreview() {
    MyArtViewerTheme {
        ArtworkSummaryCardView(
            artworkSummary = ArtworkSummary(
                id = 1,
                title = "My Title",
                author = "The Author Jr.",
                imageLink = null,
                artworkLink = "link.co",
                isFavorite = false
            ),
            onToggleFavorite = {}
        )
    }
}