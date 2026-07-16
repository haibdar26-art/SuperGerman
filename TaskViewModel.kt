package com.example.myapp.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class TaskItem(
    val id: String,
    val title: String,
    val description: String,
    val isCompleted: Boolean = false
)

class TaskViewModel : ViewModel() {

    private val _tasks = MutableStateFlow<List<TaskItem>>(
        listOf(
            TaskItem("1", "Setup Android Studio", "Download Android Studio Ladybug or latest version", true),
            TaskItem("2", "Connect Emulator or Device", "Enable Developer Options & USB Debugging", true),
            TaskItem("3", "Customize UI & Screens", "Add Jetpack Compose components and navigation", false),
            TaskItem("4", "Connect Backend / Database", "Integrate Retrofit API or Room Database", false)
        )
    )
    val tasks: StateFlow<List<TaskItem>> = _tasks.asStateFlow()

    fun addTask(title: String, description: String) {
        if (title.isBlank()) return
        val newTask = TaskItem(
            id = System.currentTimeMillis().toString(),
            title = title,
            description = description,
            isCompleted = false
        )
        _tasks.value = _tasks.value + newTask
    }

    fun toggleTaskCompletion(taskId: String) {
        _tasks.value = _tasks.value.map { task ->
            if (task.id == taskId) {
                task.copy(isCompleted = !task.isCompleted)
            } else {
                task
            }
        }
    }

    fun deleteTask(taskId: String) {
        _tasks.value = _tasks.value.filter { it.id != taskId }
    }
}
