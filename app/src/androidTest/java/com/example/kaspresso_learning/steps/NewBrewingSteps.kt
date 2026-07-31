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

    fun assertInputTeaWeightDisplayed () {
        NewBrewingScreen.inputTeaWeight.assertIsDisplayed()
    }

    fun enterTeaWeight (teaWeight: String) {
        NewBrewingScreen {
            inputTeaWeight {
                assertIsDisplayed()
                performTextInput(teaWeight)
            }
        }
    }

    fun assertGaiwanButtonDisplayed () {
        NewBrewingScreen.gaiwanButton.assertIsDisplayed()
    }

    fun selectGaiwanButton () {
        NewBrewingScreen {
            gaiwanButton {
                assertIsDisplayed()
                performClick()
            }
        }
    }

    fun assertTeaPotButtonDisplayed () {
        NewBrewingScreen.teapotButton.assertIsDisplayed()
    }

    fun selectTeaPotButton () {
        NewBrewingScreen {
            teapotButton {
                assertIsDisplayed()
                performClick()
            }
        }
    }

    fun assertInputTeaVolumeDisplayed () {
        NewBrewingScreen.inputTeaVolume.assertIsDisplayed()
    }

    fun enterTeaVolume (teaVolume: String) {
        NewBrewingScreen {
            inputTeaVolume {
                assertIsDisplayed()
                performTextInput(teaVolume)
            }
        }
    }

    fun assertMenuBrewingInfusionsDisplayed () {
        NewBrewingScreen.menuBrewingInfusions.assertIsDisplayed()
    }

    fun clickMenuBrewingInfusions () {
        NewBrewingScreen {
            menuBrewingInfusions {
                assertIsDisplayed()
                performClick()
            }
        }
    }

    fun assertBrewingInfusionsItemDisplayed(n: Int) {
        NewBrewingScreen {
            with(brewingInfusionsItem(n)) {
                assertIsDisplayed()
            }
        }
    }

    fun selectBrewingInfusionsItem(n: Int) {
        NewBrewingScreen {
            with(brewingInfusionsItem(n)) {
                assertIsDisplayed()
                performClick()
            }
        }
    }

    fun assertBrewingSaveButtonDisplayed () {
        NewBrewingScreen.brewingSaveButton.assertIsDisplayed()
    }

    fun clickBrewingSaveButton () {
        NewBrewingScreen {
            brewingSaveButton {
                assertIsDisplayed()
                performClick()
            }
        }
    }
}