package io.github.darkmun.todolist.ui.todolist.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.github.darkmun.todolist.R
import io.github.darkmun.todolist.ui.theme.TODOListTheme
import io.github.darkmun.todolist.ui.todolist.TaskUiState
import io.github.darkmun.todolist.ui.todolist.taskUiStateExample

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskDetails(taskUiState: TaskUiState, onDismiss: () -> Unit) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState
    ) {
        Column(
            modifier = Modifier
                .padding(horizontal = 30.dp)
                .padding(bottom = 20.dp)
        ) {
            Title(stringResource(R.string.task_details_title))
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = taskUiState.shortDescription,
                style = MaterialTheme.typography.titleLarge
            )
            Spacer(modifier = Modifier.height(20.dp))
            FullDescriptionText(taskUiState.fullDescription)
            Spacer(modifier = Modifier.height(20.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(intrinsicSize = IntrinsicSize.Min),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                DetailsField(
                    label = stringResource(R.string.datetime_label),
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                ) {
                    Text(
                        text = taskUiState.dateTime,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
                DetailsField(
                    label = stringResource(R.string.status_label),
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                ) {
                    StatusLabel(taskUiState.status)
                }
            }
        }
    }
}

@Composable
private fun FullDescriptionText(fullDescription: String) {
    Surface(
        color = MaterialTheme.colorScheme.background,
        contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
        shape = MaterialTheme.shapes.medium,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .padding(15.dp),
            verticalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Text(
                text = stringResource(R.string.description_title),
                style = MaterialTheme.typography.labelLarge
            )
            Text(
                text = fullDescription,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
private fun DetailsField(
    label: String,
    modifier: Modifier = Modifier,
    content: @Composable (() -> Unit)
) {
    Surface(
        shape = MaterialTheme.shapes.medium,
        modifier = modifier,
        border = BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colorScheme.outline
        ),
        color = MaterialTheme.colorScheme.surfaceContainerLow
    ) {
        Column(
            modifier = Modifier
                .padding(15.dp),
            verticalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            content()
        }
    }
}

@Preview(
    name = "Task Details",
    showBackground = true,
    showSystemUi = true
)
@Composable
fun TaskDetailsPreview() {
    TODOListTheme {
        TaskDetails(
            taskUiState = taskUiStateExample,
            onDismiss = {}
        )
    }
}