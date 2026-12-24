package com.example.kaspresso_learning.steps

import androidx.compose.ui.test.ExperimentalTestApi
import com.example.kaspresso_learning.screens.FeedScreen
import androidx.compose.ui.test.hasText as matchText
import com.example.kaspresso_learning.screens.NewBrewingScreen

object FeedSteps {

    fun assertTitleDisplayed(expectedText: String) {
        FeedScreen {
            feedTitle {
                assertIsDisplayed()
                assertTextEquals(expectedText)
            }
        }
    }

    fun assertPostDisplayed(index: Int) {
        FeedScreen {
            post(index).assertIsDisplayed()
        }
    }

    fun clickFab() {
        FeedScreen {
            fab {
                assertIsDisplayed()
                performClick()
            }
        }
    }

    @OptIn(ExperimentalTestApi::class)
    fun assertDataOnCard(
        authorName: String,
        expectedTeaName: String,
        expectedTeaType: String,
        expectedWeight: String,
        expectedVolume: String,
        expectedVessel: String,
        expectedInfusions: String? = null
    ) {
        FeedScreen.feedList.performScrollToNode(matchText(authorName))

        FeedScreen {
            with(teaNameOnCard(authorName)) {
                assertIsDisplayed()
                assertTextEquals(expectedTeaName)
            }
            with(teaTypeOnCard(authorName)) {
                assertIsDisplayed()
                assertTextEquals(expectedTeaType)
            }
            with(weightOnCard(authorName)) {
                assertIsDisplayed()
                assertTextEquals(expectedWeight)
            }
            with(volumeOnCard(authorName)) {
                assertIsDisplayed()
                assertTextEquals(expectedVolume)
            }
            with(vesselOnCard(authorName)) {
                assertIsDisplayed()
                assertTextEquals(expectedVessel)
            }
            expectedInfusions?.let {
                with(infusionsOnCard(authorName)) {
                    assertIsDisplayed()
                    assertTextEquals(it)
                }
            }
        }
    }
    fun clickSelectTea() {
        NewBrewingScreen {
            selectTeaButton {
                assertIsDisplayed()
                performClick()
            }
        }
    }

    fun openProfile() {
        FeedScreen {
            profileTab {
                assertIsDisplayed()
                performClick()
            }
        }
    }
}