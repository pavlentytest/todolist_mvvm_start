package com.example.myapplication.data.repository

import com.example.myapplication.data.model.Task

class TaskRepositoryImpl : TaskRepository {
    private val tasks = mutableListOf<Task>()

    override fun insertTask(task: Task) {
        tasks.add(task)
    }

    override fun deleteTask(task: Task) {
        tasks.removeIf { it.id == task.id }
    }

    override fun getAllTasks(searchQuery: String): MutableList<Task> {
        return if (searchQuery.isEmpty()) {
            tasks.toMutableList()
        } else {
            tasks.filter { it.title.contains(searchQuery, ignoreCase = true) }
                .toMutableList()
        }
    }
}