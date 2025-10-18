package com.example.myapplication.ui.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.model.Task
import com.example.myapplication.data.repository.TaskRepository
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.IOException


class TaskViewModel(
    private val repository: TaskRepository,
    context: Context
) : ViewModel() {
    private val _taskFlow = MutableStateFlow<List<Task>>(emptyList())
    val taskFlow = _taskFlow.asStateFlow()

    init {
        // корутина для чтения из файла
            val tasks = loadTasksFromJson(context)
            tasks.forEach { repository.insertTask(it) } 
            _taskFlow.value = repository.getAllTasks("")
    }

    fun insert(title: String, startDate: Long?, endDate: Long?) {
        val newId = (_taskFlow.value.maxOfOrNull { it.id } ?: 0) + 1
        val newTask = Task(
            id = newId,
            title = title,
            isDone = false,
            startDate = startDate,
            endDate = endDate
        )
        repository.insertTask(newTask)
        updateTaskFlow()
    }

    fun delete(task: Task) {
        repository.deleteTask(task)
        updateTaskFlow()
    }

    private fun updateTaskFlow() {
        _taskFlow.value = repository.getAllTasks("")
    }

    private fun loadTasksFromJson(context: Context): List<Task> {
        return try {
            val jsonString = context.assets.open("tasks.json").bufferedReader().use { it.readText() }
            val gson = Gson()
            val taskListType = object : TypeToken<List<Task>>() {}.type
            gson.fromJson(jsonString, taskListType) ?: emptyList()
        } catch (e: IOException) {
            e.printStackTrace()
            emptyList()
        }
    }
}
class TaskViewModelFactory(
    private val repository: TaskRepository,
    private val context: Context
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(TaskViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return TaskViewModel(repository, context) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}