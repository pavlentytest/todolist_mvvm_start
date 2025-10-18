package com.example.myapplication.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.data.model.Task
import com.example.myapplication.ui.viewmodel.TaskViewModel
import com.example.myapplication.util.formatDate


@Composable
fun TaskItem(task: Task, viewModel: TaskViewModel) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = task.title,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "Done: ${task.isDone}",
                    style = MaterialTheme.typography.bodySmall
                )
                task.startDate?.let {
                    Text(
                        text = "Start: ${formatDate(it)}",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
                task.endDate?.let {
                    Text(
                        text = "End: ${formatDate(it)}",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
            Checkbox(
                checked = task.isDone,
                onCheckedChange = {}
            )
            IconButton(onClick = { viewModel.delete(task) }) {
                Icon(Icons.Default.Delete, contentDescription = "Delete task")
            }
        }
    }
}