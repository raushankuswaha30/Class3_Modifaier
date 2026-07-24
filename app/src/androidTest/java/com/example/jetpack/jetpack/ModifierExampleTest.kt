package com.example.jetpack.jetpack

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import org.junit.Rule
import org.junit.Test

class ModifierExampleTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun modifierExample_isDisplayed() {
        composeTestRule.setContent {
            ModifierExample()
        }

        // Check if the Column is displayed
        composeTestRule.onNodeWithTag("MainColumn").assertIsDisplayed()
        
        // Check if the Row is displayed
        composeTestRule.onNodeWithTag("MainRow").assertIsDisplayed()
    }
}
