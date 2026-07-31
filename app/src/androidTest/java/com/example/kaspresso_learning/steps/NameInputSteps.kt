package com.example.kaspresso_learning.steps

import com.example.kaspresso_learning.screens.NameInputScreen

object NameInputSteps {

    fun assertInputTitleDisplayed () {
        NameInputScreen {
            inputTitle {
                assertIsDisplayed()
                assertTextEquals("Как вас зовут?")
            }
        }
    }

    fun assertInputTextDisplayed () {
        NameInputScreen.inputText.assertIsDisplayed()
    }

    fun assertInputLoginButtonDisplayed () {
        NameInputScreen.inputLoginButton.assertIsDisplayed()
    }

    fun enterName(userName: String) {
        NameInputScreen {
            inputText {
                assertIsDisplayed()
                performTextInput(userName)
            }
        }
    }

    fun clickInputLoginButton () {
        NameInputScreen {
            inputLoginButton {
                assertIsDisplayed()
                performClick()
            }
        }
    }
}