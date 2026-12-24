package com.example.kaspresso_learning.tests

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
            NameInputSteps.typeName("Тестер")
        }

        step("Нажать на кнопку «Войти»") {
            NameInputSteps.clickLoginBtn()
        }

        step("Проверить отображение заголовка-приветствие на экране ленты") {
            FeedSteps.assertTitleDisplayed("Привет, Тестер!")
        }

        step("Проверить отображение поста") {
            FeedSteps.assertPostDisplayed(0)
        }
    }
}