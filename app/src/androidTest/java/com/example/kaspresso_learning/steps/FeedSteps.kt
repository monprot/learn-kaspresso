package com.example.kaspresso_learning.steps

import com.example.kaspresso_learning.screens.FeedScreen

object FeedSteps {
    fun assertFeedTitleDisplayed () {
        FeedScreen {
            feedTitle {
                assertIsDisplayed()
                assertTextContains("Тестер", true)
            }
        }
    }

    fun assertFeedPostDisplayed (index: Int) {
        FeedScreen {
            feedPost(index).assertIsDisplayed()
        }
    }

    fun assertFeedFabDisplayed () {
        FeedScreen.fab.assertIsDisplayed()
    }

    fun clickFeedFab () {
        FeedScreen{
            fab {
                assertIsDisplayed()
                performClick()
            }
        }
    }

    fun assertDataOnCard (
        authorName: String,
        expectedTeaName: String,
        expectedTeaType: String,
        expectedWeight: String,
        expectedVolume: String,
        expectedVessel: String
    ) {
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
        }
    }

    fun assertProfileButtonDisplayed () {
        FeedScreen.profileButton.assertIsDisplayed()
    }

    fun clickProfileButton () {
        FeedScreen {
            profileButton {
                assertIsDisplayed()
                performClick()
            }
        }
    }
}