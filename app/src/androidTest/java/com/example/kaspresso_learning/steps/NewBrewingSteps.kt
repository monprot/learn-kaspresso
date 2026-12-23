package com.example.kaspresso_learning.steps

import com.example.kaspresso_learning.screens.NewBrewingScreen

object NewBrewingSteps {

    fun assertTeaSelected(expected: String) {
        NewBrewingScreen {
            selectedTeaName {
                assertIsDisplayed()
                assertTextContains(expected)
            }
        }
    }

    fun typeWeight(weight: String) {
        NewBrewingScreen {
            weightField {
                assertIsDisplayed()
                performTextInput(weight)
            }

        }

    }

    fun typeVolume(volume: String) {
        NewBrewingScreen {
            volumeField {
                assertIsDisplayed()
                performTextInput(volume)
            }
        }
    }

    fun selectVesselGaiwan() {
        NewBrewingScreen {
            vesselGaiwanChip {
                assertIsDisplayed()
                performClick()
            }
        }
    }

    fun selectInfusions(count: Int) {
        NewBrewingScreen {
            infusionsDropdown {
                assertIsDisplayed()
                performClick()
            }
            with(infusionsItem(count)) {
                assertIsDisplayed()
                performClick()
            }
        }
    }

    fun clickSave() {
        NewBrewingScreen {
            saveButton {
                assertIsDisplayed()
                performClick()
            }
        }
    }

}