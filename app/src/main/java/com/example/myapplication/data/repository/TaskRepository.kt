package com.example.myapplication.data.repository

import com.example.myapplication.data.model.Task
import kotlinx.coroutines.flow.Flow

interface TaskRepository {

    fun insertTask(task: Task)

    fun deleteTask(task: Task)

    fun getAllTasks(
        searchQuery: String,
    ): MutableList<Task>

}