package com.example.kaspresso_learning.tests

import androidx.compose.ui.test.ExperimentalTestApi
import com.example.kaspresso_learning.BaseTestCase
import com.example.kaspresso_learning.data.TeaType
import com.example.kaspresso_learning.screens.TeaSelectScreen
import com.example.kaspresso_learning.shared_steps.LoginSharedSteps
import com.example.kaspresso_learning.steps.FeedSteps
import org.junit.Test
import androidx.compose.ui.test.hasText as matchText

class TeaCatalogScrollTest : BaseTestCase() {

    @OptIn(ExperimentalTestApi::class)
    @Test
    fun checkTeaCatalogScroll() = run {
        step("Залогиниться через LoginSharedSteps.login()") {
            LoginSharedSteps.login()
        }
        step("Нажать FAB (кнопка «+») для создания новой записи") {
            FeedSteps.clickFab()
        }
        step("Нажать «Выбрать чай»") {
            FeedSteps.clickSelectTea()
        }
        step("Выбрать категорию «Улун»") {
            TeaSelectScreen {
                with(teaType(TeaType.OOLONG.ordinal)) {
                    assertIsDisplayed()
                    performClick()
                }
            }
        }
        step("Проверить, что первый сорт списка — «Те Гуаньинь» — отображается") {
            TeaSelectScreen {
                with(teaItem(TE_GUAN_YIN_ID)) {
                    assertIsDisplayed()
                }
            }
        }
        step("Проскроллить список по индексу до элемента «Мао Се (Волосистый Краб)» (index 17") {
            TeaSelectScreen.teaList.performScrollToIndex(MAO_XIE_INDEX)
            TeaSelectScreen {
                with(teaItem(MAO_XIE_ID)) {
                    assertIsDisplayed()
                }
            }
        }
        step("Проскроллить через performScrollToNode до последнего Улуна — «Габа Али Шань»") {
            TeaSelectScreen.teaList.performScrollToNode(matchText(GABA_ALI_SHAN_NAME))
            TeaSelectScreen {
                with(teaItem(GABA_ALI_SHAN_ID)) {
                    assertIsDisplayed()
                }
            }
        }
        step("Проскроллить к началу списка (index 0) — «Те Гуаньинь» снова видна") {
            TeaSelectScreen.teaList.performScrollToIndex(0)
            TeaSelectScreen {
                with(teaItem(TE_GUAN_YIN_ID)) {
                    assertIsDisplayed()
                }
            }
        }
    }

    private companion object {
        // Порядок у лунов фиксирован в TeaRepository.allTeas (id 18..50, всего 33 сорта)
        const val TE_GUAN_YIN_ID = 18    // index 0
        const val MAO_XIE_INDEX = 17     // index в отфильтрованном списке у лунов
        const val MAO_XIE_ID = 35        // «Мао Се (Волосистый Краб)»
        const val GABA_ALI_SHAN_ID = 50  // последний улун
        const val GABA_ALI_SHAN_NAME = "Габа Али Шань"
    }
}