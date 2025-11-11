package com.example.template.ui.helpers.pages

import androidx.compose.ui.test.onAllNodesWithTag

class CharacterDetailsPage : Page() {

    override fun verify(): Boolean {
        return composeTestRule?.onAllNodesWithTag("characterdetails")?.fetchSemanticsNodes()?.isNotEmpty() ?: false
    }
}