package com.willchu.myartviewer.domains.details.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.willchu.myartviewer.ui.theme.MyArtViewerTheme

@Composable
fun CustomGridRow(label: String, value: String, modifier: Modifier = Modifier) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        modifier = modifier
    ) {
        Text(
            label,
            style = MaterialTheme.typography.labelLarge,
            modifier = Modifier.fillMaxWidth(0.3f)
        )
        Text(
            value,
            style = MaterialTheme.typography.labelMedium,
        )
    }
}

@Preview(showBackground = true)
@Composable
fun CustomGridRowPreview() {
    val cornerShape = RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp)
    MyArtViewerTheme {
        CustomGridRow(
            label = "Medium",
            value = "Acrylic Paint",
            modifier = Modifier
                .fillMaxWidth()
                .clip(cornerShape)
                .border(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.outlineVariant,
                    shape = cornerShape
                )
                .padding(vertical = 8.dp, horizontal = 16.dp)
        )
    }
}