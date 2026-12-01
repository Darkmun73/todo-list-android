package io.github.darkmun.todolist.ui.todolist

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import io.github.darkmun.todolist.domain.model.Task
import io.github.darkmun.todolist.domain.model.TaskStatus
import io.github.darkmun.todolist.domain.repository.TaskRepository
import io.github.darkmun.todolist.domain.usecase.AddTaskUseCase
import io.github.darkmun.todolist.domain.usecase.DeleteTaskUseCase
import io.github.darkmun.todolist.domain.usecase.MarkTaskDoneUseCase
import io.github.darkmun.todolist.domain.usecase.MarkTaskInProgressUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TodoListViewModel @Inject constructor(
    private val taskRepository: TaskRepository,
    private val addTaskUseCase: AddTaskUseCase,
    private val deleteTaskUseCase: DeleteTaskUseCase,
    private val markTaskInProgressUseCase: MarkTaskInProgressUseCase,
    private val markTaskDoneUseCase: MarkTaskDoneUseCase
) : ViewModel() {
    private val selectedList = MutableStateFlow(TodoListType.ALL)
    private val networkError = MutableStateFlow(false)

    val uiState = combine(
        taskRepository.observeTasks()
            .catch { throwable ->
                Log.e("TodoListViewModel", "Error with database connection", throwable)
                networkError.value = true
                emit(emptyList())
            },
        selectedList,
        networkError
    ) { tasks, selected, hasNetworkError ->
        TodoListUiState(
            selectedList = selected,
            taskList = tasks
                .filter { task -> selected.matches(task.status) }
                .mapNotNull(Task::toUiState),
            networkError = hasNetworkError
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = TodoListUiState()
    )

    fun selectList(listType: TodoListType) {
        selectedList.value = listType
    }

    private fun TodoListType.matches(status: TaskStatus): Boolean = when (this) {
        TodoListType.ALL -> true
        TodoListType.NEW -> status == TaskStatus.NEW
        TodoListType.IN_PROGRESS -> status == TaskStatus.IN_PROGRESS
        TodoListType.DONE -> status == TaskStatus.DONE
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
