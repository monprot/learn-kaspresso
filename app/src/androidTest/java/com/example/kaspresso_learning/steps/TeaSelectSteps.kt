package com.example.kaspresso_learning.steps

import androidx.compose.ui.test.ExperimentalTestApi
import com.example.kaspresso_learning.screens.TeaSelectScreen
import androidx.compose.ui.test.hasText as matchText

object TeaSelectSteps {

    fun selectCategory(ordinal: Int) {
        TeaSelectScreen {
            with(teaType(ordinal)) {
                assertIsDisplayed()
                performClick()
            }
        }
    }

    @OptIn(ExperimentalTestApi::class)
    fun selectVariety(id: Int, name: String) {
        TeaSelectScreen.teaList.performScrollToNode(matchText(name))
        TeaSelectScreen {
            with(teaItem(id)) {
                assertIsDisplayed()
                performClick()
            }
        }
    }
}