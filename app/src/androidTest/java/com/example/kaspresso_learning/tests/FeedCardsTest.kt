package com.example.kaspresso_learning.tests

import com.example.kaspresso_learning.BaseTestCase
import com.example.kaspresso_learning.shared_steps.LoginSharedSteps
import com.example.kaspresso_learning.steps.FeedSteps
import org.junit.Test

class FeedCardsTest : BaseTestCase() {

    @Test
    fun checkFeedCards() = run {
        step("Залогиниться и открыть ленту") {
            LoginSharedSteps.login()
        }

        step("Проверить карточку Алексея") {
            FeedSteps.assertDataOnCard(
                authorName = "Алексей",
                expectedTeaName = "Сенча",
                expectedTeaType = "Зелёный",
                expectedWeight = "5 г",
                expectedVolume = "150 мл",
                expectedVessel = "Гайвань"
            )
        }

        step("Проверить карточку Марии") {
            FeedSteps.assertDataOnCard(
                authorName = "Мария",
                expectedTeaName = "Ассам",
                expectedTeaType = "Красный",
                expectedWeight = "7 г",
                expectedVolume = "200 мл",
                expectedVessel = "Чайник"
            )
        }

        step("Проверить карточку Дмитрия") {
            FeedSteps.assertDataOnCard(
                authorName = "Дмитрий",
                expectedTeaName = "Да Хун Пао",
                expectedTeaType = "Улун",
                expectedWeight = "8 г",
                expectedVolume = "250 мл",
                expectedVessel = "Гайвань"
            )
        }
    }
}