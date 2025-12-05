package com.example.todosample.model

import com.example.todosample.model.Todo

sealed interface TodoUiState {
    data class Success(val todos: List<Todo>) : TodoUiState
    object Error : TodoUiState
    object Loading : TodoUiState
}
