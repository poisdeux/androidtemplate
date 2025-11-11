package com.example.template.presentation.feature.episodesandcharacters.ui.screens.template

import androidx.lifecycle.viewModelScope
import com.example.template.domain.usecase.GetAllItemsUseCase
import com.example.template.domain.vo.Result
import com.example.template.navigation.NavigationDestination
import com.example.template.navigation.Navigator
import com.example.template.presentation.utilities.viewmodel.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ExampleViewModel @Inject constructor(
    private val navigator: Navigator,
    private val getAllItemsUseCase: GetAllItemsUseCase
) : BaseViewModel<ExampleState, ExampleAction>(ExampleState.Loading) {

    override fun onUiStateStartCollecting() {
        viewModelScope.launch {
            getAllItemsUseCase().let {
                when (it) {
                    is Result.Failure -> onAction(ExampleAction.ShowError(error = it.error))
                    is Result.Success -> onAction(ExampleAction.OnItemsLoaded(items = it.result))
                }
            }
        }
    }

    override fun onActionReceived(action: ExampleAction) {
        viewModelScope.launch {
            when (action) {
                is ExampleAction.OnItemClicked -> navigator.navigate(NavigationDestination.ItemRoute(action.itemId.value))
                is ExampleAction.OnItemsLoaded,
                is ExampleAction.ShowError -> { /* DO NOTHING */ }
            }
        }
    }
}