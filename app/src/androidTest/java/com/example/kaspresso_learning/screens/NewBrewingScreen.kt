package com.example.kaspresso_learning.screens

import com.example.kaspresso_learning.Tags
import io.github.kakaocup.compose.node.element.ComposeScreen
import io.github.kakaocup.compose.node.element.KNode

object NewBrewingScreen : ComposeScreen<NewBrewingScreen>() {

    val selectTeaButton: KNode = child {
        hasTestTag(Tags.BREWING_SELECT_TEA)
    }

    val selectedTeaName: KNode = child {
        hasTestTag(Tags.BREWING_SELECTED_TEA_NAME)
    }

    val weightField: KNode = child {
        hasTestTag(Tags.BREWING_WEIGHT)
    }

    val volumeField: KNode = child {
        hasTestTag(Tags.BREWING_VOLUME)
    }

    val vesselGaiwanChip: KNode = child {
        hasTestTag(Tags.BREWING_VESSEL_GAIWAN)
    }

    val infusionsDropdown: KNode = child {
        hasTestTag(Tags.BREWING_INFUSIONS)
    }

    val saveButton: KNode = child {
        hasTestTag(Tags.BREWING_SAVE)
    }

    fun infusionsItem(index: Int): KNode = child {
        hasTestTag("${Tags.BREWING_INFUSIONS_ITEM}_$index")
    }

}