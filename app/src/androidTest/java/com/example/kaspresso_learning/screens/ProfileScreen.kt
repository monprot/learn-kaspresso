package com.example.kaspresso_learning.screens

import com.example.kaspresso_learning.Tags
import io.github.kakaocup.compose.node.element.ComposeScreen
import io.github.kakaocup.compose.node.element.KNode
import androidx.compose.ui.test.hasTestTag as matchTag

object ProfileScreen : ComposeScreen<ProfileScreen> () {

    fun profileHistoryItem(index: Int): KNode = child() {
        hasTestTag("${Tags.PROFILE_HISTORY_ITEM}_$index")
    }

    fun getTeaNameOnHistoryItem(index:Int, teaName: String): KNode = child() {
        hasParent(matchTag("${Tags.PROFILE_HISTORY_ITEM}_$index"))
        hasText(teaName)
    }

    fun getDetailsOnHistoryItem(index: Int, details: String): KNode = child() {
        hasParent(matchTag("${Tags.PROFILE_HISTORY_ITEM}_$index"))
        hasText(details)
    }
}