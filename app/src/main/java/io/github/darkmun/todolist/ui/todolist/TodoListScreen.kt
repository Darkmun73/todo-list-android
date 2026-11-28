package io.github.darkmun.todolist.ui.todolist

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedFilterChip
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import io.github.darkmun.todolist.R
import io.github.darkmun.todolist.ui.icons.add
import io.github.darkmun.todolist.ui.theme.TODOListTheme

@Composable
fun TodoListScreen(viewModel: TodoListViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    TodoListScreen(
        uiState = uiState,
        onSelectList = viewModel::selectList
    )
}

@Composable
fun TodoListScreen(
    uiState: TodoListUiState,
    onSelectList: (TodoListType) -> Unit
) {
    var showBottomSheet by remember { mutableStateOf(false) }

    Scaffold(
        modifier = Modifier
            .fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        floatingActionButton = { AddTaskButton { showBottomSheet = true } }
    ) { innerPadding ->
        if (showBottomSheet) {
            AddTaskDialog(onDismiss = { showBottomSheet = false })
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
                        label = { Text(stringResource(type.getLabelResourceId())) }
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AddTaskDialog(onDismiss: () -> Unit) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val scope = rememberCoroutineScope()
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState
    ) {
        Column(
            modifier = Modifier
                .padding(horizontal = 30.dp)
                .padding(bottom = 20.dp)
        ) {
            Title(stringResource(R.string.new_task))
            Spacer(modifier = Modifier.height(7.dp))
            Text(
                text = stringResource(R.string.what_to_do_title),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(20.dp))
            val shortDescriptionFieldState = rememberTextFieldState()
            val shortDescriptionIsEmpty by remember {
                derivedStateOf { shortDescriptionFieldState.text.toString() == "" }
            }
            NewTaskField(
                label = stringResource(R.string.short_description_label),
                hint = stringResource(R.string.short_description_hint),
                modifier = Modifier.fillMaxWidth(),
                state = shortDescriptionFieldState,
                lineLimits = TextFieldLineLimits.SingleLine
            )
            Spacer(modifier = Modifier.height(15.dp))
            NewTaskField(
                label = stringResource(R.string.full_description_label),
                hint = stringResource(R.string.full_description_hint),
                modifier = Modifier.fillMaxWidth(),
                lineLimits = TextFieldLineLimits.MultiLine(
                    minHeightInLines = 5,
                    maxHeightInLines = 5
                )
            )
            Spacer(modifier = Modifier.height(10.dp))
            CreateTaskButton(
                onClick = {},
                enabled = !shortDescriptionIsEmpty,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
fun Title(text: String) {
    Text(
        text = text.uppercase(),
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )
}

@Composable
fun NewTaskField(
    label: String,
    hint: String,
    modifier: Modifier = Modifier,
    state: TextFieldState = rememberTextFieldState(),
    lineLimits: TextFieldLineLimits = TextFieldLineLimits.Default
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        OutlinedTextField(
            state = state,
            shape = MaterialTheme.shapes.medium,
            modifier = modifier,
            colors = OutlinedTextFieldDefaults.colors().copy(
                focusedContainerColor = TODOListTheme.extendedColors.surfaceVariant2,
                unfocusedContainerColor = TODOListTheme.extendedColors.surfaceVariant2,
                focusedPlaceholderColor = TODOListTheme.extendedColors.onSurfaceVariant3,
                unfocusedPlaceholderColor = TODOListTheme.extendedColors.onSurfaceVariant3
            ),
            placeholder = {Text(text = hint)},
            lineLimits = lineLimits,
            scrollState = rememberScrollState()
        )
    }
}

@Composable
private fun CreateTaskButton(
    onClick: () -> Unit,
    enabled: Boolean,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        enabled = enabled
    ) {
        Text(stringResource(R.string.create_new_task_button))
    }
}

@Preview(
    name = "Light Mode",
    showBackground = true,
    showSystemUi = true
)
@Composable
fun TodoListScreenPreview() {
    TODOListTheme {
        TodoListScreen()
    }
}

@Preview(
    name = "Add Task Dialog",
    showBackground = true,
    showSystemUi = true
)
@Composable
fun AddTaskDialogPreview() {
    TODOListTheme {
        AddTaskDialog({})
    }
}
