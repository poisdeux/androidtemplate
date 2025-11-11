package com.example.template.ui.helpers.pages

import androidx.compose.ui.test.junit4.AndroidComposeTestRule

abstract class Page {

    companion object {
        var composeTestRule: AndroidComposeTestRule<*, *>? = null
    }

    init {
        // Try setting up the page for 10 seconds
        // This should minimize the amount of flaky tests
        composeTestRule?.waitUntil(10000) {
            verify()
        }
    }

    /**
     * Override to check if page is correctly loaded
     */
    protected abstract fun verify(): Boolean
}
