package com.example.myapplication.data.model

data class Task(
    val id: Int,
    var title: String,
    var isDone: Boolean = false,
    var startDate: Long? = null,
    var endDate: Long? = null
)