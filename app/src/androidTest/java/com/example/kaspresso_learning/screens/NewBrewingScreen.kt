package com.example.kaspresso_learning.screens

import androidx.compose.ui.test.hasTestTag
import com.example.kaspresso_learning.Tags
import io.github.kakaocup.compose.node.element.ComposeScreen
import io.github.kakaocup.compose.node.element.KNode

object NewBrewingScreen : ComposeScreen<NewBrewingScreen> () {

    val selectTeaButton : KNode = child () {
        hasTestTag(Tags.BREWING_SELECT_TEA)
    }

    val inputTeaWeight: KNode = child () {
        hasTestTag(Tags.BREWING_WEIGHT)
    }

    val gaiwanButton: KNode = child () {
        hasTestTag(Tags.BREWING_VESSEL_GAIWAN)
    }

    val teapotButton: KNode = child () {
        hasTestTag(Tags.BREWING_VESSEL_TEAPOT)
    }

    val inputTeaVolume: KNode = child () {
        hasTestTag(Tags.BREWING_VOLUME)
    }

    val menuBrewingInfusions: KNode = child () {
        hasTestTag(Tags.BREWING_INFUSIONS)
    }

    fun brewingInfusionsItem(n: Int): KNode = child () {
        hasTestTag("${Tags.BREWING_INFUSIONS_ITEM}_$n")
    }

    val brewingSaveButton: KNode = child () {
        hasTestTag(Tags.BREWING_SAVE)
    }
}