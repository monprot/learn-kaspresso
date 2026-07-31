package com.example.kaspresso_learning.tests

import com.example.kaspresso_learning.BaseTestCase
import com.example.kaspresso_learning.shared_steps.LoginSharedSteps
import com.example.kaspresso_learning.steps.FeedSteps
import com.example.kaspresso_learning.steps.NewBrewingSteps
import com.example.kaspresso_learning.steps.ProfileSteps
import com.example.kaspresso_learning.steps.TeaSelectSteps
import org.junit.Test

class FinalTest : BaseTestCase() {

    @Test
    fun endToEnd() = run {
        step("Авторизоваться через LoginSharedSteps.login()") {
            LoginSharedSteps.login()
        }

        step("Нажать FAB (кнопка «+»)") {
            FeedSteps.clickFeedFab()
        }

        step("Нажать «Выбрать чай»") {
            NewBrewingSteps.clickSelectTeaButton()
        }

        step("Выбрать категорию «Улун»") {
            TeaSelectSteps.selectTeaType(3)
        }

        step("Выбрать сорт «Ми Лань Сян (Медовая Орхидея)»") {
            TeaSelectSteps.scrollTealistToNode("Ми Лань Сян (Медовая Орхидея)")
            TeaSelectSteps.clickTeaItem(38, "Ми Лань Сян (Медовая Орхидея)")
        }

        step("Ввести вес — 6") {
            NewBrewingSteps.enterTeaWeight("6")
        }

        step("Выбрать посуду — Гайвань") {
            NewBrewingSteps.selectGaiwanButton()
        }

        step("Ввести объём — 100") {
            NewBrewingSteps.enterTeaVolume("100")
        }

        step("Выбрать количество проливов — 5") {
            NewBrewingSteps.clickMenuBrewingInfusions()
            NewBrewingSteps.selectBrewingInfusionsItem(5)
        }

        step("Нажать «Сохранить»") {
            NewBrewingSteps.clickBrewingSaveButton()
        }

        step("Проверить новую карточку в ленте") {
            FeedSteps.assertDataOnCard(
                "Тестер",
                "Ми Лань Сян (Медовая Орхидея)",
                "Улун",
                "6 г",
                "100 мл",
                "Гайвань"
            )
        }

        step("Перейти в Профиль (через нижнюю навигацию)") {
            FeedSteps.clickProfileButton()
        }

        step("Проверить запись в профиле") {
            ProfileSteps.assertDataOnHistoryItem(
                0,
                "Ми Лань Сян (Медовая Орхидея)",
                "Улун",
                "6 г",
                "100 мл",
                "Гайвань",
                "5"
            )
        }
    }
}