package com.example.kaspresso_learning.steps

import com.example.kaspresso_learning.screens.NewBrewingScreen

object NewBrewingSteps {

    fun assertSelectTeaButtonDisplayed () {
        NewBrewingScreen {
            selectTeaButton {
                assertIsDisplayed()
            }
        }
    }

    fun clickSelectTeaButton () {
        NewBrewingScreen {
            selectTeaButton {
                assertIsDisplayed()
                performClick()
            }
        }
    }
}