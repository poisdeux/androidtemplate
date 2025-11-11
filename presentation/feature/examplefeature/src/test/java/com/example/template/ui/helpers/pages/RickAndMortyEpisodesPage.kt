package com.example.template.ui.helpers.pages

import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.performClick
import com.example.template.domain.vo.CharacterIdentifier

class RickAndMortyEpisodesPage : Page() {

    override fun verify(): Boolean {
        return composeTestRule?.onAllNodesWithTag("episode")?.fetchSemanticsNodes()?.isNotEmpty() ?: false
    }

    fun clickOnEpisode(episodeName: String): RickAndMortyEpisodesPage {
        composeTestRule?.apply {
            onNode(hasText(episodeName, ignoreCase = true)).performClick()
            waitUntil(2000) {
                onAllNodesWithText("Character with id", substring = true, ignoreCase = true)
                    .fetchSemanticsNodes()
                    .isNotEmpty()
            }
        }
        return this
    }

    fun clickOnCharacter(characterIdentifier: CharacterIdentifier) : CharacterDetailsPage {
        composeTestRule?.apply {
            onNode(hasText("Character with id ${characterIdentifier.value}", ignoreCase = true)).apply{
                performClick()
            }

        }

        return CharacterDetailsPage()
    }
}