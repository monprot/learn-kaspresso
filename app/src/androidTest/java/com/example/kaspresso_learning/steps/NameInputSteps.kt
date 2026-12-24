package com.example.kaspresso_learning.steps

import com.example.kaspresso_learning.screens.NameInputScreen

object NameInputSteps {

    fun typeName(name: String) {
        NameInputScreen {
            nameInputText {
                assertIsDisplayed()
                performTextInput(name)
            }
        }
    }

    fun clickLoginBtn() {
        NameInputScreen {
            nameLoginButton {
                assertIsDisplayed()
                performClick()
            }
        }
    }

    fun assertTitleDisplayed(expectedText: String) {
        NameInputScreen {
            nameInputTitle {
                assertIsDisplayed()
                assertTextEquals(expectedText)
            }
        }
    }

    fun assertInputFieldDisplayed() {
        NameInputScreen.nameInputText.assertIsDisplayed()
    }

    fun assertLoginButtonDisplayed() {
        NameInputScreen.nameLoginButton.assertIsDisplayed()
    }
}