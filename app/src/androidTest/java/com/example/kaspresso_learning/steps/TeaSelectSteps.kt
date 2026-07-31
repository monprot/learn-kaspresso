package com.example.kaspresso_learning.steps

import androidx.compose.ui.test.ExperimentalTestApi
import com.example.kaspresso_learning.screens.TeaSelectScreen
import androidx.compose.ui.test.hasTestTag as matchTag
import androidx.compose.ui.test.hasText as matchText

object TeaSelectSteps {

    fun assertTeaListDisplayed () {
        TeaSelectScreen {
            teaList.assertIsDisplayed()
        }
    }

    fun assertTeaTypeDisplayed(ordinal: Int) {
        TeaSelectScreen {
            teaType(ordinal).assertIsDisplayed()
        }
    }

    fun selectTeaType(ordinal: Int) {
        TeaSelectScreen {
            with(teaType(ordinal)) {
                assertIsDisplayed()
                performClick()
            }
        }
    }

    @OptIn(ExperimentalTestApi::class)
    fun scrollTeaListToIndex(index: Int) {
        TeaSelectScreen{
            teaList{
                assertIsDisplayed()
                performScrollToIndex(index)
            }
        }
    }

    fun assertTeaItemDisplayed(id: Int, teaName: String) {
        TeaSelectScreen {
            with(teaItem(id)) {
                assertIsDisplayed()
                assertTextEquals(teaName)
            }
        }
    }

    fun clickTeaItem(id: Int, teaName: String) {
        TeaSelectScreen {
            with(teaItem(id)) {
                assertIsDisplayed()
                assertTextEquals(teaName)
                performClick()
            }
        }
    }

    @OptIn(ExperimentalTestApi::class)
    fun scrollTealistToNode(teaName: String) {
        TeaSelectScreen {
            teaList {
                assertIsDisplayed()
                performScrollToNode(matchText(teaName))
            }
        }
    }
}