package com.example.kaspresso_learning.steps

import com.example.kaspresso_learning.screens.ProfileScreen

object ProfileSteps {

    fun assertName(expected: String) {
        ProfileScreen {
            name {
                assertIsDisplayed()
                assertTextEquals(expected)
            }
        }
    }

    fun assertCount(expected: String) {
        ProfileScreen {
            count {
                assertIsDisplayed()
                assertTextEquals(expected)
            }
        }
    }

    fun assertHistoryItemDisplayed(index: Int) {
        ProfileScreen {
            with(historyItem(index)) {
                assertIsDisplayed()
            }
        }
    }

        fun assertTextDisplayed(expected: String) {
            ProfileScreen {
                with(text(expected)) {
                    assertIsDisplayed()
                }
            }
        }
    }