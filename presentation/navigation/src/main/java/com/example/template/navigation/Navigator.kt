package com.example.template.navigation

import androidx.navigation.NavOptionsBuilder
import kotlinx.coroutines.flow.Flow

interface Navigator {
    val startDestination: NavigationDestination
    val navigationActions: Flow<NavigationAction>

    suspend fun navigate(destination: NavigationDestination, navOptions: NavOptionsBuilder.() -> Unit = {})
    suspend fun navigateUp()
}