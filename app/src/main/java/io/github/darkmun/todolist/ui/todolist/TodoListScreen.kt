package io.github.darkmun.todolist.ui.todolist

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ElevatedFilterChip
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import io.github.darkmun.todolist.R
import io.github.darkmun.todolist.domain.model.TaskStatus
import io.github.darkmun.todolist.ui.icons.add
import io.github.darkmun.todolist.ui.theme.TODOListTheme
import io.github.darkmun.todolist.ui.todolist.components.AddTaskDialog
import io.github.darkmun.todolist.ui.todolist.components.TaskCard
import io.github.darkmun.todolist.ui.todolist.components.TaskDetails

@Composable
fun TodoListScreen(viewModel: TodoListViewModel = hiltViewModel()) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    TodoListScreen(
        uiState = uiState,
        onSelectList = viewModel::selectList,
        onAddTask = viewModel::addTask,
        onDeleteTask = viewModel::deleteTask,
        onMarkTaskInProgress = viewModel::markTaskInProgress,
        onMarkTaskDone = viewModel::markTaskDone
    )
}

@Composable
fun TodoListScreen(
    uiState: TodoListUiState,
    onSelectList: (TodoListType) -> Unit,
    onAddTask: (shortDescription: String, fullDescription: String) -> Unit,
    onDeleteTask: (taskId: String) -> Unit,
    onMarkTaskInProgress: (taskId: String, taskStatus: TaskStatus) -> Unit,
    onMarkTaskDone: (taskId: String, taskStatus: TaskStatus) -> Unit
) {
    var showBottomSheet by remember { mutableStateOf(false) }
    var selectedTask by remember { mutableStateOf<TaskUiState?>(null) }

    Scaffold(
        modifier = Modifier
            .fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        floatingActionButton = { AddTaskButton { showBottomSheet = true } }
    ) { innerPadding ->
        if (showBottomSheet) {
            AddTaskDialog(onDismiss = { showBottomSheet = false }, onAddTask = onAddTask)
        }
        selectedTask?.let {
            TaskDetails(
                taskUiState = it,
                onDismiss = { selectedTask = null }
            )
        }
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(horizontal = 30.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.SpaceEvenly,
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                TodoListType.entries.forEach { type ->
                    ElevatedFilterChip(
                        selected = uiState.selectedList == type,
                        onClick = { onSelectList(type) },
                        label = { Text(
                            text = stringResource(type.getLabelResourceId()),
                            overflow = TextOverflow.Ellipsis,
                            softWrap = false
                        )
                        }
                    )
                }
            }
            if (uiState.networkError) {
                Text(
                    text = stringResource(R.string.database_connection_error),
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(13.dp)
            ) {
                items(uiState.taskList) { taskUiState ->
                    TaskCard(
                        onClick = { selectedTask = taskUiState },
                        onDelete = { onDeleteTask(taskUiState.id) },
                        onMarkInProgress = {
                            onMarkTaskInProgress(
                                taskUiState.id,
                                taskUiState.status
                            )
                        },
                        onMarkDone = {
                            onMarkTaskDone(
                                taskUiState.id,
                                taskUiState.status
                            )
                        },
                        taskUiState = taskUiState
                    )
                }
            }
        }
    }
}

@Composable
private fun AddTaskButton(onAddTask: () -> Unit) {
    ExtendedFloatingActionButton(
        onClick = onAddTask,
        icon = {
            Icon(
                imageVector = add,
                contentDescription = null
            )
        },
        text = {
            Text(
                text = stringResource(R.string.new_task),
                fontWeight = FontWeight.Bold
            )
        }
    )
}

@Preview(
    name = "Light Mode",
    showBackground = true,
    showSystemUi = true
)
@Composable
fun TodoListScreenPreview() {
    TODOListTheme {
        TodoListScreen(
            uiState = TodoListUiState(),
            onSelectList = { },
            onAddTask = { _, _ -> },
            onDeleteTask = { _ -> },
            onMarkTaskInProgress = { _, _ -> },
            onMarkTaskDone = { _, _ -> }
        )
    }
}
