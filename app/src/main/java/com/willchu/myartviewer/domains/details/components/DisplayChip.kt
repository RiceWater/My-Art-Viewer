package com.willchu.myartviewer.domains.details.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.willchu.myartviewer.R
import com.willchu.myartviewer.ui.theme.MyArtViewerTheme

@Composable
fun DisplayChip(text: String, modifier: Modifier = Modifier, resourceId: Int? = null) {
    if (resourceId != null) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            modifier = modifier
        ) {
            Icon(
                painter = painterResource(resourceId),
                contentDescription = text
            )
            Text(
                text,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSecondaryContainer
            )
        }
    } else {
        Text(
            text,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = modifier
        )
    }
}

@Preview(showBackground = true)
@Composable
fun DisplayChipPreview() {
    MyArtViewerTheme {
        DisplayChip(
            text = stringResource(R.string.public_domain),
            resourceId = R.drawable.globe,
            modifier = Modifier
                .clip(RoundedCornerShape(size = 8.dp))
                .background(Color.Gray)
                .padding(horizontal = 16.dp, vertical = 8.dp)
        )
    }
}
