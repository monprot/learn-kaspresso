package com.example.kaspresso_learning.steps

import androidx.compose.ui.test.hasAnySibling
import com.example.kaspresso_learning.screens.ProfileScreen
import androidx.compose.ui.test.hasText as matchText

object ProfileSteps {

    fun assertDataOnHistoryItem (
        index: Int,
        teaName: String,
        teaType: String,
        teaWeight: String,
        teaVolume: String,
        teaVessel: String,
        teaInfusions: String) {
        ProfileScreen {
            val details = "$teaType · $teaWeight · $teaVolume · $teaVessel · $teaInfusions прол."

            with(getTeaNameOnHistoryItem(index, teaName)) {
                assertIsDisplayed()
                assertTextEquals(teaName)
            }
            with(getDetailsOnHistoryItem(index, details)) {
                assertIsDisplayed()
                assertTextEquals(details)
            }
        }
    }
}