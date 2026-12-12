package com.willchu.myartviewer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSearchBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.willchu.myartviewer.domains.home.HomeViewModel
import com.willchu.myartviewer.domains.shared.models.ArtworkSummary
import com.willchu.myartviewer.ui.theme.MyArtViewerTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import kotlin.Int
import kotlin.String

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyArtViewerTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    HomeScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = viewModel()
) {
    val artworkSummaryList = remember { viewModel.artworkSummaryList.value.toList() }
    Column(modifier = modifier) {
        val searchBarState = rememberSearchBarState()
        SearchBar(
            state = searchBarState,
            inputField = {
                SearchBarDefaults.InputField(
                    query = "",
                    onQueryChange = { },
                    onSearch = { },
                    expanded = false,
                    onExpandedChange = {  }
                )
            }
        )

        ArtworkSummaryScrollView(artworkSummaryList = artworkSummaryList)
    }
}

@Composable
fun ArtworkSummaryScrollView(
    artworkSummaryList: List<ArtworkSummary>,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()
    Column(
        modifier = modifier
            .verticalScroll(state = scrollState)
            .fillMaxWidth()
    ) {
        artworkSummaryList.forEach {
            Column(modifier = Modifier) {
                Text(text = it.title)
                Text(text = it.author)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ArtworkSummaryScrollViewPreview() {
    val artworkSummaryList = List(12) { index ->
        ArtworkSummary(id = index,
            title = "String",
            author =  "String",
            imageId = "String",
            link = "String")
    }
    MyArtViewerTheme {
        ArtworkSummaryScrollView(artworkSummaryList = artworkSummaryList)
    }
}