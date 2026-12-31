package com.willchu.myartviewer

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsOn
import androidx.compose.ui.test.isDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithContentDescription
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onFirst
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.willchu.myartviewer.domains.home.HomeScreen
import com.willchu.myartviewer.domains.home.HomeViewModel
import com.willchu.myartviewer.ui.theme.MyArtViewerTheme
import okio.IOException
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Instrumented test, which will execute on an Android device.
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
@RunWith(AndroidJUnit4::class)
class ExampleInstrumentedTest {
    @Test
    fun useAppContext() {
        // Context of the app under test.
        val appContext = InstrumentationRegistry.getInstrumentation().targetContext
        assertEquals("com.willchu.myartviewer", appContext.packageName)
    }

    @get:Rule
    val composableTestRule = createComposeRule()

    @Test
    fun when_launching_app_user_sees_searchbar_and_a_list_of_artwork_summary_views_after_loading() {
        val viewModel = HomeViewModel(networkService = MockNetworkService())
        composableTestRule.setContent {
            MyArtViewerTheme {
                HomeScreen(viewModel = viewModel)
            }
        }
        composableTestRule.waitUntil {
            composableTestRule.onAllNodesWithText("Search artworks or artists")
                .fetchSemanticsNodes().isNotEmpty()
        }
        composableTestRule.onNodeWithText("Search artworks or artists").assertIsDisplayed()
    }

    @Test
    fun when_user_hearts_an_artwork_card_then_the_heart_toggles_to_filled_state() {
        val viewModel = HomeViewModel(networkService = MockNetworkService())
        composableTestRule.setContent {
            MyArtViewerTheme {
                HomeScreen(viewModel = viewModel)
            }
        }
        composableTestRule.waitUntil {
            composableTestRule.onAllNodesWithContentDescription("heart icon").onFirst()
                .isDisplayed()
        }
        composableTestRule.onAllNodesWithContentDescription("heart icon")
            .onFirst()
            .performClick()
            .assertIsOn()
    }

    @Test
    fun when_launching_app_with_no_internet_user_sees_no_internet_screen() {
        val viewModel = HomeViewModel(
            networkService = MockNetworkService(
                error = Pair(1, IOException("No Internet"))
            )
        )

        composableTestRule.setContent {
            MyArtViewerTheme {
                HomeScreen(viewModel = viewModel)
            }
        }
        composableTestRule.waitUntil {
            composableTestRule.onNodeWithText("Retry").isDisplayed()
        }
        composableTestRule.onNodeWithText("Retry").assertIsDisplayed()
    }

    @Test
    fun when_user_types_searchbar_then_it_stores_text() {
        val viewModel = HomeViewModel(networkService = MockNetworkService())
        composableTestRule.setContent {
            MyArtViewerTheme {
                HomeScreen(viewModel = viewModel)
            }
        }
        composableTestRule.waitUntil {
            composableTestRule.onAllNodesWithContentDescription("heart icon").onFirst()
                .isDisplayed()
        }

        composableTestRule.onNodeWithText("Search artworks or artists").performClick()
            .performTextInput("ASD")
        composableTestRule.onNodeWithText("ASD").assertIsDisplayed()
    }
}