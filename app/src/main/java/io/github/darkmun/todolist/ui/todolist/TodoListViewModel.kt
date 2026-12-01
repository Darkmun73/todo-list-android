package io.github.darkmun.todolist.ui.todolist

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import io.github.darkmun.todolist.domain.model.Task
import io.github.darkmun.todolist.domain.model.TaskStatus
import io.github.darkmun.todolist.domain.repository.TasksRepository
import io.github.darkmun.todolist.domain.usecase.AddTaskUseCase
import io.github.darkmun.todolist.domain.usecase.DeleteTaskUseCase
import io.github.darkmun.todolist.domain.usecase.MarkTaskDoneUseCase
import io.github.darkmun.todolist.domain.usecase.MarkTaskInProgressUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TodoListViewModel @Inject constructor (
    val tasksRepository: TasksRepository,
    val addTaskUseCase: AddTaskUseCase,
    val deleteTaskUseCase: DeleteTaskUseCase,
    val markTaskInProgressUseCase: MarkTaskInProgressUseCase,
    val markTaskDoneUseCase: MarkTaskDoneUseCase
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

    private fun updateList(taskList: List<Task>) {
        _uiState.update { current ->
            current.copy(
                taskList = taskList.mapNotNull(Task::toUiState)
            )
        }
    }

    fun addTask(shortDescription: String, fullDescription: String) {
        viewModelScope.launch {
            addTaskUseCase(shortDescription, fullDescription)
        }
    }

    fun deleteTask(taskId: String) {
        viewModelScope.launch {
            deleteTaskUseCase(taskId)
        }
    }

    fun markTaskInProgress(taskId: String, taskStatus: TaskStatus) {
        viewModelScope.launch {
            markTaskInProgressUseCase(taskId, taskStatus)
        }
    }

    fun markTaskDone(taskId: String, taskStatus: TaskStatus) {
        viewModelScope.launch {
            markTaskDoneUseCase(taskId, taskStatus)
        }
    }
}
