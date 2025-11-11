package com.example.template.presentation.resources.ui.compose.components

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.template.presentation.resources.R
import com.example.template.presentation.resources.ui.theme.AndroidTemplateTheme
import com.example.template.presentation.resources.ui.theme.TextStyles

@Composable
fun ErrorMessage(
    message: String,
    onAction: (ErrorMessageAction) -> Unit
) {
    AlertDialog(
        title = {
            Text(
                text = stringResource(R.string.error),
                style = TextStyles.title
            )
        },
        text = {
            Text(text = message)
        },
        confirmButton = { },
        onDismissRequest = {
            onAction(ErrorMessageAction.OnDismiss)
        },
        dismissButton = {
            TextButton(
                onClick = {
                    onAction(ErrorMessageAction.OnDismiss)
                }
            ) {
                Text(stringResource(R.string.dismiss))
            }
        }
    )
}

sealed class ErrorMessageAction {
    object OnDismiss : ErrorMessageAction()
}

@Preview(showBackground = true)
@Composable
private fun ErrorMessagePreview() {
    AndroidTemplateTheme {
        ErrorMessage(
            message = "Something went wrong",
            onAction = {}
        )

    }
}