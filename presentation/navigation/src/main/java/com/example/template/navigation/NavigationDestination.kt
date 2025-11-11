package com.example.template.navigation

import androidx.lifecycle.SavedStateHandle
import com.example.template.domain.vo.ItemId
import kotlinx.serialization.Serializable

sealed class NavigationDestination {
    @Serializable
    object AllItemsRoute : NavigationDestination()

    @Serializable
    data class ItemRoute(val itemId: Int) : NavigationDestination() {
        companion object {
            fun from(savedStateHandle: SavedStateHandle): ItemId? {
                return savedStateHandle.get<Int>("itemId")?.let {
                    ItemId(it)
                }
            }
        }
    }
}