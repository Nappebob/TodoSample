package com.example.todosample.viewmodel

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todosample.model.TodoUiState
import com.example.todosample.model.TodosApi
import kotlinx.coroutines.launch

class TodoViewModel : ViewModel() {

    var todoUiState: TodoUiState by mutableStateOf(TodoUiState.Loading)
        private set

    private var todosApi: TodosApi? = null

    init {
        getTodosList()
    }

    private fun getTodosList() {
        viewModelScope.launch {
            todoUiState = TodoUiState.Loading
            try {
                todosApi = TodosApi.getInstance()
                val todos = todosApi!!.getTodos()
                todoUiState = TodoUiState.Success(todos)
            } catch (e: Exception) {
                Log.d("TODOVIEWMODEL", e.message.toString())
                todoUiState = TodoUiState.Error
            }
        }
    }
}
