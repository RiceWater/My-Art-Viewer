package com.willchu.myartviewer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.willchu.myartviewer.domains.home.HomeViewModel
import com.willchu.myartviewer.ui.theme.MyArtViewerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyArtViewerTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    HomeScreen(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun HomeScreen(
    name: String,
    viewModel: HomeViewModel = viewModel(),
    modifier: Modifier = Modifier
) {
    Button(onClick = {
        viewModel.fetchArtworkSummaries(page = 1)
    }) {
        Text(name)
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyArtViewerTheme {
        HomeScreen("Android")
    }
}