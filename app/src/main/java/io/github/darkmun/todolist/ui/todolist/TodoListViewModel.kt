package io.github.darkmun.todolist.ui.todolist

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import io.github.darkmun.todolist.domain.model.Task
import io.github.darkmun.todolist.domain.repository.TasksRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TodoListViewModel @Inject constructor (
    val tasksRepository: TasksRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(TodoListUiState())
    val uiState = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            tasksRepository.observeTasks()
                .catch { throwable ->
                    Log.e("TodoListViewModel", "Error with database connection", throwable)
                    _uiState.update { it.copy(networkError = true) }
                }
                .collect { tasks ->
                    _uiState.update { it.copy(networkError = false) }
                    updateList(tasks)
                }
        }
    }

    fun selectList(listType: TodoListType) {
        _uiState.update { current ->
            current.copy (
                selectedList = listType
            )
        }
    }

    fun updateList(taskList: List<Task>) {
        _uiState.update { current ->
            current.copy(
                taskList = taskList.map(Task::toUiState)
            )
        }
    }
}