package com.example.template.app.navigation

import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.template.navigation.NavigationAction
import com.example.template.navigation.NavigationDestination
import com.example.template.navigation.Navigator
import com.example.template.presentation.feature.episodesandcharacters.ui.screens.template.ExampleScreen
import com.example.template.presentation.utilities.compose.LifecycleAwareFlowCollector

@Composable
fun NavGraph(
    modifier: Modifier = Modifier,
    navController: NavHostController,
    navigator: Navigator,
) {
    val episodesListState = rememberLazyListState()

    LifecycleAwareFlowCollector(flow = navigator.navigationActions) { action ->
        when (action) {
            is NavigationAction.Navigate -> navController.navigate(action.destination) {
                action.navOptions(this)
            }

            NavigationAction.NavigateUp -> navController.navigateUp()
        }
    }

    NavHost(
        navController = navController,
        startDestination = navigator.startDestination,
        modifier = modifier
    ) {
        composable<NavigationDestination.AllItemsRoute> { entry ->
            ExampleScreen()
        }
        composable<NavigationDestination.ItemRoute> { entry ->
            ExampleScreen()
        }
    }
}