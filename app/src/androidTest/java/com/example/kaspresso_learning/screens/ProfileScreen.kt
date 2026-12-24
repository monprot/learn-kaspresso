package com.example.kaspresso_learning.screens

import com.example.kaspresso_learning.Tags
import io.github.kakaocup.compose.node.element.ComposeScreen
import io.github.kakaocup.compose.node.element.KNode

object ProfileScreen : ComposeScreen<ProfileScreen>() {

    val name: KNode = child {
        hasTestTag(Tags.PROFILE_NAME)
    }

    val count: KNode = child {
        hasTestTag(Tags.PROFILE_COUNT)
    }

    fun historyItem(index: Int): KNode = child {
        hasTestTag("${Tags.PROFILE_HISTORY_ITEM}_$index")
    }

    fun text(expectedText: String): KNode = child {
        hasText(expectedText)
    }
}