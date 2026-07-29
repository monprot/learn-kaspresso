package com.example.kaspresso_learning.tests

import com.example.kaspresso_learning.BaseTestCase
import com.example.kaspresso_learning.shared_steps.LoginSharedSteps
import com.example.kaspresso_learning.steps.FeedSteps
import org.junit.Test


class FeedCardsTest : BaseTestCase() {

    @Test
    fun checkFeedCards() {
        run {
            step("Авторизация и переход к фиду через общий шаг") {
                LoginSharedSteps.login()
            }

            step("Проверка данных на карточках 1") {
                FeedSteps.assertDataOnCard(
                    "Алексей",
                    "Сенча",
                    "Зелёный",
                    "5 г",
                    "150 мл",
                    "Гайвань"
                )
            }

            step("Проверка данных на карточках 2") {
                FeedSteps.assertDataOnCard(
                    "Мария",
                    "Ассам",
                    "Красный",
                    "7 г",
                    "200 мл",
                    "Чайник"
                )
            }

            step("Проверка данных на карточках 3") {
                FeedSteps.assertDataOnCard(
                    "Дмитрий",
                    "Да Хун Пао",
                    "Улун",
                    "8 г",
                    "250 мл",
                    "Гайвань"
                )
            }
        }
    }
}

