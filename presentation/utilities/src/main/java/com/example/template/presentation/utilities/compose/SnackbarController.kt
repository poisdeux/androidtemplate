package com.example.template.presentation.utilities.compose

import androidx.compose.material3.SnackbarDuration
import com.example.template.presentation.utilities.R
import com.example.template.presentation.utilities.vo.StringResource
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow

sealed class SnackbarData {
    abstract val message: StringResource
    abstract val duration: SnackbarDuration
    abstract val action: SnackbarAction?

    data class ShortMessage(
        override val message: StringResource,
        override val duration: SnackbarDuration = SnackbarDuration.Short,
        override val action: SnackbarAction? = null
    ) : SnackbarData()

    data class Action(
        override val message: StringResource,
        override val action: SnackbarAction,
        override val duration: SnackbarDuration = SnackbarDuration.Indefinite
    ) : SnackbarData()

    data class DismissableMessage(
        override val message: StringResource,
        override val duration: SnackbarDuration = SnackbarDuration.Long,
        override val action: SnackbarAction = SnackbarAction(StringResource(R.string.dismiss), {})
    ) : SnackbarData()
}

data class SnackbarAction(val label: StringResource, val action: () -> Unit)

object SnackbarController {
    private val _onShowSnackbar = Channel<SnackbarData>()
    val onShowSnackbar = _onShowSnackbar.receiveAsFlow()

    suspend fun show(snackbarData: SnackbarData) {
        _onShowSnackbar.send(snackbarData)
    }
}