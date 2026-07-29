package com.example.kaspresso_learning

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.kaspersky.kaspresso.testcases.api.testcase.TestCase
import org.junit.Rule
import org.junit.Test

class NameEditScreenTest : TestCase() {
    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun checkNameEditScreen() = run {
        step("Нажать на аватар") {
            composeTestRule
                .onNodeWithTag("${Tags.AVATAR_ICON}_2")
                .assertIsDisplayed()
                .performClick()
        }

        step("Нажать кнопку «Далее»") {
            composeTestRule
                .onNodeWithTag(Tags.AVATAR_NEXT_BUTTON)
                .assertIsDisplayed()
                .performClick()
        }

        step("Проверить текст заголовка «Как вас зовут?»") {
            composeTestRule
                .onNodeWithTag(Tags.NAME_INPUT_TITLE)
                .assertIsDisplayed()
                .assertTextEquals("Как вас зовут?")
        }

        step("Проверить наличие поля ввода") {
            composeTestRule
                .onNodeWithTag(Tags.NAME_INPUT_TEXT)
                .assertIsDisplayed()
        }

        step("Проверить наличие кнопки с текстом «Войти»") {
            composeTestRule
                .onNodeWithText("Войти")
                .assertIsDisplayed()
        }
    }
}