package com.example.template.presentation.feature.episodesandcharacters.ui.screens.template

import com.example.template.domain.enum.ErrorTypes
import com.example.template.domain.vo.ItemId
import com.example.template.presentation.utilities.viewmodel.BaseState

sealed class ExampleState : BaseState {
    object Loading : ExampleState()
    data class ShowItems(
        val items: List<ItemId>,
        val error: ErrorTypes? = null
    ) : ExampleState()
    data class ShowItemDetails(
        val itemId: ItemId,
        val error: ErrorTypes? = null
    ) : ExampleState()
}