package com.example.kaspresso_learning.tests

import com.example.kaspresso_learning.BaseTestCase
import com.example.kaspresso_learning.data.TeaType
import com.example.kaspresso_learning.shared_steps.LoginSharedSteps
import com.example.kaspresso_learning.steps.FeedSteps
import com.example.kaspresso_learning.steps.NewBrewingSteps
import com.example.kaspresso_learning.steps.ProfileSteps
import com.example.kaspresso_learning.steps.TeaSelectSteps
import org.junit.Test

class BrewTeaTest : BaseTestCase() {

    @Test
    fun checkBrewTea() = run {
        step("Авторизоваться") {
            LoginSharedSteps.login()
        }

        step("Нажать FAB (кнопка «+»)") {
            FeedSteps.clickFab()
        }

        step("Нажать «Выбрать чай»") {
            FeedSteps.clickSelectTea()
        }

        step("Выбрать категорию «Улун»") {
            TeaSelectSteps.selectCategory(TeaType.OOLONG.ordinal)
        }

        step("Выбрать сорт «Ми Лань Сян (Медовая Орхидея)»") {
            TeaSelectSteps.selectVariety(id = 38, name = "Ми Лань Сян (Медовая Орхидея)")
        }

        step("Ввести вес — 6") {
            NewBrewingSteps.typeWeight("6")
        }

        step("Выбрать посуду — Гайвань") {
            NewBrewingSteps.selectVesselGaiwan()
        }

        step("Ввести объём — 100") {
            NewBrewingSteps.typeVolume("100")
        }

        step("Выбрать количество проливов — 5") {
            NewBrewingSteps.selectInfusions(5)
        }

        step("Нажать «Сохранить»") {
            NewBrewingSteps.clickSave()
        }

        step("Проверить новую карточку в ленте") {
            FeedSteps.assertDataOnCard(
                authorName = "Тестер",
                expectedTeaName = "Ми Лань Сян (Медовая Орхидея)",
                expectedTeaType = "Улун",
                expectedWeight = "6 г",
                expectedVolume = "100 мл",
                expectedVessel = "Гайвань",
                expectedInfusions = "5 прол."
            )
        }

        step("Перейти в Профиль (через нижнюю навигацию)") {
            FeedSteps.openProfile()
        }

        step("Проверить запись в профиле") {
            ProfileSteps.assertName("Тестер")
            ProfileSteps.assertCount("Записей: 1")
            ProfileSteps.assertHistoryItemDisplayed(0)
            ProfileSteps.assertTextDisplayed("Ми Лань Сян (Медовая Орхидея)")
            ProfileSteps.assertTextDisplayed("Улун · 6 г · 100 мл · Гайвань · 5 прол.")
        }
    }
}