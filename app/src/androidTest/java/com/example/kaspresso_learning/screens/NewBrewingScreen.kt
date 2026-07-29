package com.example.kaspresso_learning.screens

import com.example.kaspresso_learning.Tags
import io.github.kakaocup.compose.node.element.ComposeScreen
import io.github.kakaocup.compose.node.element.KNode

object NewBrewingScreen : ComposeScreen<NewBrewingScreen> () {

    val selectTeaButton : KNode = child () {
        hasTestTag(Tags.BREWING_SELECT_TEA)
    }
}