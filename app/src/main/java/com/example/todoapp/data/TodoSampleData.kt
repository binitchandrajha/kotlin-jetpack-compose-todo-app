package com.example.todoapp.data

import com.example.todoapp.model.TodoItem

object TodoSampleData {
    val todoList = listOf<TodoItem>(
        TodoItem(1, "Buy groceries", false),
        TodoItem(2, "Finish Android project", true),
        TodoItem(3, "Walk the dog", false),
        TodoItem(4, "Workout", false),
        TodoItem(5, "Read a book", true)
    )
}