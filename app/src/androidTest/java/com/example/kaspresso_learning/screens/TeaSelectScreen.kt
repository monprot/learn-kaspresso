package com.example.kaspresso_learning.screens

import com.example.kaspresso_learning.Tags
import io.github.kakaocup.compose.node.element.ComposeScreen
import io.github.kakaocup.compose.node.element.KNode

object TeaSelectScreen : ComposeScreen<TeaSelectScreen>() {

    /** LazyColumn списка (тег стоит на контейнере и на списке категорий, и на списке сортов). */
    val teaList: KNode = child {
        hasTestTag(Tags.TEA_SELECT_CONTAINER)
    }

    fun teaType(ordinal: Int): KNode = child {
        hasTestTag("${Tags.TEA_TYPE}_$ordinal")
    }

    fun teaItem(id: Int): KNode = child {
        hasTestTag("${Tags.TEA_ITEM}_$id")
    }
}