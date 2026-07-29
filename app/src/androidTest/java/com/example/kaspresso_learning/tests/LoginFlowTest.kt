package com.example.kaspresso_learning.tests

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import com.example.kaspresso_learning.Tags
import com.example.kaspresso_learning.BaseTestCase
import com.example.kaspresso_learning.steps.AvatarSelectSteps
import com.example.kaspresso_learning.steps.FeedSteps
import com.example.kaspresso_learning.steps.NameInputSteps
import org.junit.Test

class LoginFlowTest : BaseTestCase() {

    @Test
    fun loginToFeed() = run {
        step("Нажать на второй аватар") {
            AvatarSelectSteps.selectAvatar(1)
        }

        step("Нажать 'Далее'") {
            AvatarSelectSteps.clickNextBtn()
        }

        step("Ввести имя «Тестер» в поле ввода") {
            NameInputSteps.enterName("Тестер")
        }

        step("Нажать на кнопку «Войти»") {
            NameInputSteps.clickInputLoginButton()
        }

        step("Проверить отображение заголовка-приветствие на экране ленты") {
            FeedSteps.assertFeedTitleDisplayed()
        }

        step("Проверить отображение поста") {
            FeedSteps.assertFeedPostDisplayed(0)
        }
    }
}