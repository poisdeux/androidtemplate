package com.example.template.ui.screens

import androidx.compose.ui.test.junit4.AndroidComposeTestRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.template.ui.helpers.pages.Page
import org.junit.After
import org.junit.Before
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
abstract class UiTest {
    @Before
    fun setup() {
        Page.composeTestRule = getComposeTestRule()
    }

    @After
    fun tearDown() {
        Page.composeTestRule = null
    }

    abstract fun getComposeTestRule(): AndroidComposeTestRule<*, *>
}