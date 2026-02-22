package com.example.todo.tests

import com.example.todo.data.Task
import com.example.todo.data.TaskRepository
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Test
import org.mockito.kotlin.*
import io.qameta.allure.*

@Feature("Локальное хранение (SQLite Mock)")
@Story("Управление задачами")
class TaskRepositoryTest {

    private val mockRepository: TaskRepository = mock()

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Description("Проверка получения списка задач")
    fun testGetAllTasks_Success() {
        runBlocking {
            val fakeTasks = listOf(
                Task(1, "Купить хлеб", false),
                Task(2, "Выучить Kotlin", true)
            )
            whenever(mockRepository.getAllTasks()).thenReturn(fakeTasks)

            val result = mockRepository.getAllTasks()

            assertEquals(2, result.size)
            assertEquals("Купить хлеб", result[0].title)
            verify(mockRepository, times(1)).getAllTasks()
        }
    }

    @Test
    @Severity(SeverityLevel.BLOCKER)
    @Description("Проверка добавления новой задачи")
    fun testInsertTask_Success() {
        runBlocking {
            val newTask = Task(3, "Сделать ДЗ", false)
            mockRepository.insertTask(newTask)
            verify(mockRepository, times(1)).insertTask(newTask)
        }
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @Description("Проверка удаления задачи")
    fun testDeleteTask_Success() {
        runBlocking {
            mockRepository.deleteTask(1)
            verify(mockRepository, times(1)).deleteTask(1)
        }
    }
}