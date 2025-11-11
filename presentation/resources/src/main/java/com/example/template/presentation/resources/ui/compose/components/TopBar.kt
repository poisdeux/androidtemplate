package com.example.template.presentation.resources.ui.compose.components

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.template.presentation.resources.R
import com.example.template.presentation.resources.ui.theme.AndroidTemplateTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar(
    modifier: Modifier = Modifier,
    title: String = stringResource(R.string.app_name),
    isBackNavigationEnabled: Boolean = false,
    onAction: (TopBarAction) -> Unit
) {
    Column(
        modifier = modifier
    ) {
        TopAppBar(
            colors = topAppBarColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                titleContentColor = MaterialTheme.colorScheme.primary,
            ),
            title = {
                Text(title)
            },
            navigationIcon = {
                if (isBackNavigationEnabled) {
                IconButton(onClick = {
                    onAction(TopBarAction.NavigateBack)
                }) {
                    Icon(
                        painter = painterResource(R.drawable.outline_arrow_back_24),
                        contentDescription = stringResource(R.string.back_navigation_button)
                    )
                }
                    }
            }
        )
    }
}

sealed class TopBarAction {
    object NavigateBack : TopBarAction()
}

@Preview(showBackground = true)
@Composable
private fun TopBarPreview() {
    AndroidTemplateTheme {
        TopBar(
            onAction = {}
        )
    }
}

