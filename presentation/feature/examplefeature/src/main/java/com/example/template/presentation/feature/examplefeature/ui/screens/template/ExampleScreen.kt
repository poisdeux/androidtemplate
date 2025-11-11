package com.example.template.presentation.feature.episodesandcharacters.ui.screens.template

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.template.presentation.resources.R
import com.example.template.presentation.resources.ui.compose.components.ErrorMessage
import com.example.template.presentation.resources.ui.compose.components.LoadingIndicator
import com.example.template.presentation.resources.ui.compose.components.TopBar

@Composable
fun ExampleScreen(
    modifier: Modifier = Modifier,
    viewModel: ExampleViewModel = hiltViewModel(),
) {
    val uiState = viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        modifier = modifier,
        topBar = {
            TopBar(
                title = stringResource(R.string.app_name),
                isBackNavigationEnabled = false,
                onAction = { }
            )
        }
    ) { innerPadding ->
        when (val state = uiState.value) {
            is ExampleState.ShowItemDetails -> {
                ErrorMessage("Failed to show item ${state.itemId.value}\nItem screen not yet implemented.") { }
            }

            ExampleState.Loading -> Box(
                modifier = Modifier.fillMaxSize()
            ) {
                LoadingIndicator(modifier = Modifier
                    .padding(innerPadding)
                    .align(Alignment.Center)
                )
            }

            is ExampleState.ShowItems -> {
                ErrorMessage("Items screen not yet implemented.") { }
            }
        }
    }
}

