package com.example.kaspresso_learning

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import com.kaspersky.kaspresso.testcases.api.testcase.TestCase
import org.junit.Rule
import org.junit.Test

class LoginFlowTest : TestCase () {
    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun LoginFlowTest() = run {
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

        step("Ввести имя «Тестер» в поле ввода") {
            composeTestRule
                .onNodeWithTag(Tags.NAME_INPUT_TEXT)
                .assertIsDisplayed()
                .performTextInput("Тестер")
        }

        step("Нажать кнопку «Войти» по новому тегу") {
            composeTestRule
                .onNodeWithTag(Tags.NAME_INPUT_LOGIN_BUTTON)
                .assertIsDisplayed()
                .performClick()
        }

        step("Открылась лента") {
            composeTestRule
                .onNodeWithTag(Tags.FEED_CONTAINER)
                .assertIsDisplayed()
        }

        step("Заголовок содержит текст «Привет, Тестер!»") {
            composeTestRule
                .onNodeWithTag(Tags.FEED_TITLE)
                .assertIsDisplayed()
                .assertTextEquals("Привет, Тестер!")
        }

        step("В ленте есть хотя бы один пост — feed_post_0 отображается") {
            composeTestRule
                .onNodeWithTag("${Tags.FEED_POST}_0")
                .assertIsDisplayed()
        }
    }
}