package com.example.template.ui.screens

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.junit4.AndroidComposeTestRule
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import com.example.template.domain.vo.CharacterIdentifier
import com.example.template.ui.helpers.pages.RickAndMortyEpisodesPage
import org.junit.Rule
import org.junit.Test

class OpenCharacterDetailsTest : UiTest() {
    @get:Rule
    val testRule = createAndroidComposeRule<ComponentActivity>()

    override fun getComposeTestRule(): AndroidComposeTestRule<*, *> {
        return testRule
    }

    @Test
    fun `Open character details page when character is clicked`() {
        RickAndMortyEpisodesPage()
            .clickOnEpisode("lawnmower dog")
            .clickOnCharacter(CharacterIdentifier(1))
    }
}