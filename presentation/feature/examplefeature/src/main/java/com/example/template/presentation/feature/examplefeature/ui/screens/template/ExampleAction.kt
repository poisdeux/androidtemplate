package com.example.template.presentation.feature.episodesandcharacters.ui.screens.template

import com.example.template.domain.enum.ErrorTypes
import com.example.template.domain.vo.ItemId
import com.example.template.presentation.feature.episodesandcharacters.ui.screens.template.ExampleState.Loading
import com.example.template.presentation.feature.episodesandcharacters.ui.screens.template.ExampleState.ShowItemDetails
import com.example.template.presentation.feature.episodesandcharacters.ui.screens.template.ExampleState.ShowItems
import com.example.template.presentation.utilities.viewmodel.BaseAction

sealed class ExampleAction : BaseAction<ExampleState> {
    data class ShowError(val error: ErrorTypes) : ExampleAction() {
        override fun reduce(state: ExampleState): ExampleState {
            return when (state) {
                Loading -> ShowItems(
                    items = listOf(),
                    error = error
                )
                is ShowItems -> state.copy(error = error)
                is ShowItemDetails -> state.copy(error = error)
            }
        }
    }

    data class OnItemsLoaded(val items: List<ItemId>) : ExampleAction() {
        override fun reduce(state: ExampleState): ExampleState {
            return when (state) {
                is ShowItems,
                Loading -> ShowItems(items = items)
                is ShowItemDetails -> state
            }
        }
    }

    data class OnItemClicked(val itemId: ItemId) : ExampleAction() {
        override fun reduce(state: ExampleState): ExampleState {
            return when (state) {
                Loading,
                is ShowItems,
                is ShowItemDetails -> ShowItemDetails(itemId = itemId)
            }
        }
    }
}