package com.example.todo.data

interface TaskRepository {
    suspend fun getAllTasks(): List<Task>
    suspend fun insertTask(task: Task)
    suspend fun deleteTask(id: Int)
    suspend fun updateTask(task: Task)
}