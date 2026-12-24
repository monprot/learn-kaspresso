package com.example.kaspresso_learning.screens

import com.example.kaspresso_learning.Tags
import io.github.kakaocup.compose.node.element.ComposeScreen
import io.github.kakaocup.compose.node.element.KNode
import androidx.compose.ui.test.hasTestTag as matchTag
import androidx.compose.ui.test.hasText as matchText


object FeedScreen : ComposeScreen<FeedScreen>() {

    val feedTitle: KNode = child {
        hasTestTag(Tags.FEED_TITLE)
    }

    val feedList: KNode = child {
        hasTestTag(Tags.FEED_LIST)
    }

    val fab: KNode = child {
        hasTestTag(Tags.FEED_FAB)
    }

    fun post(index: Int): KNode = child {
        hasTestTag("${Tags.FEED_POST}_$index")
    }

    fun teaNameOnCard(authorName: String): KNode = child {
        hasTestTag(Tags.FEED_POST_TEA_NAME)
        hasAnySibling(matchText(authorName) and matchTag(Tags.FEED_POST_AUTHOR_NAME))
    }

    fun teaTypeOnCard(authorName: String): KNode = child {
        hasTestTag(Tags.FEED_POST_TEA_TYPE)
        hasAnySibling(matchText(authorName) and matchTag(Tags.FEED_POST_AUTHOR_NAME))
    }

    fun weightOnCard(authorName: String): KNode = child {
        hasTestTag(Tags.FEED_POST_WEIGHT)
        hasAnySibling(matchText(authorName) and matchTag(Tags.FEED_POST_AUTHOR_NAME))
    }

    fun volumeOnCard(authorName: String): KNode = child {
        hasTestTag(Tags.FEED_POST_VOLUME)
        hasAnySibling(matchText(authorName) and matchTag(Tags.FEED_POST_AUTHOR_NAME))
    }

    fun vesselOnCard(authorName: String): KNode = child {
        hasTestTag(Tags.FEED_POST_VESSEL)
        hasAnySibling(matchText(authorName) and matchTag(Tags.FEED_POST_AUTHOR_NAME))
    }

    fun infusionsOnCard(authorName: String): KNode = child {
        hasTestTag(Tags.FEED_POST_INFUSIONS)
        hasAnySibling(matchText(authorName) and matchTag(Tags.FEED_POST_AUTHOR_NAME))
    }

    val profileTab: KNode = child {
        hasText("Профиль")
    }
}