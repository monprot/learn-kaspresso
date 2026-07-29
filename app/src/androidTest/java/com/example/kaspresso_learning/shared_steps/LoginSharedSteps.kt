package com.example.kaspresso_learning.shared_steps

import com.example.kaspresso_learning.steps.AvatarSelectSteps
import com.example.kaspresso_learning.steps.FeedSteps
import com.example.kaspresso_learning.steps.NameInputSteps

object LoginSharedSteps {

    fun login(avatarIndex: Int = 0, userName: String = "Тестер") {
        AvatarSelectSteps.selectAvatar(avatarIndex)
        AvatarSelectSteps.clickNextBtn()
        NameInputSteps.enterName(userName)
        NameInputSteps.clickInputLoginButton()
        FeedSteps.assertFeedTitleDisplayed()
    }
}