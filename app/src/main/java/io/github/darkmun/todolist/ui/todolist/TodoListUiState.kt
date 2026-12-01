package io.github.darkmun.todolist.ui.todolist

data class TodoListUiState(
    var selectedList: TodoListType = TodoListType.ALL,
    var taskList: List<TaskUiState> = emptyList(),
    var networkError: Boolean = false
)