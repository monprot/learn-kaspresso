package com.example.kaspresso_learning.tests

import com.example.kaspresso_learning.BaseTestCase
import com.example.kaspresso_learning.shared_steps.LoginSharedSteps
import com.example.kaspresso_learning.steps.FeedSteps
import com.example.kaspresso_learning.steps.NewBrewingSteps
import com.example.kaspresso_learning.steps.TeaSelectSteps
import org.junit.Test

class TeaCatalogScrollTest : BaseTestCase () {

    @Test
    fun scrollTeaCatalog() = run {
        step("Авторизация и переход к фиду через общий шаг") {
            LoginSharedSteps.login()
        }

        step("Нажать FAB (кнопка «+») для создания новой записи") {
            FeedSteps.clickFeedFab()
        }

        step("Нажать «Выбрать чай»") {
            NewBrewingSteps.clickSelectTeaButton()
        }

        step("Выбрать категорию «Улун»") {
            TeaSelectSteps.selectTeaType(3)
        }

        step("Проверить, что первый сорт списка — «Те Гуаньинь» — отображается") {
            TeaSelectSteps.assertTeaItemDisplayed(18, "Те Гуаньинь")
        }

        step("Проскроллить список по индексу до элемента «Мао Се (Волосистый Краб)» (index 17) и проверить, что элемент отображается") {
            TeaSelectSteps.scrollTeaListToIndex(17)
            TeaSelectSteps.assertTeaItemDisplayed(35, "Мао Се (Волосистый Краб)")
        }

        step("Проскроллить с помощью performScrollToNode до последнего Улуна — «Габа Али Шань» — и проверить отображение") {
            TeaSelectSteps.scrollTealistToNode("Габа Али Шань")
            TeaSelectSteps.assertTeaItemDisplayed(50, "Габа Али Шань")
        }

        step("Проскроллить обратно к началу списка (index 0) и убедиться, что «Те Гуаньинь» снова видна") {
            TeaSelectSteps.scrollTeaListToIndex(0)
            TeaSelectSteps.assertTeaItemDisplayed(18, "Те Гуаньинь")
        }
    }
}