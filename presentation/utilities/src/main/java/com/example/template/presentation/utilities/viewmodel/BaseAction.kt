package com.example.template.presentation.utilities.viewmodel

interface BaseAction<State> {
    fun reduce(state: State): State
}
