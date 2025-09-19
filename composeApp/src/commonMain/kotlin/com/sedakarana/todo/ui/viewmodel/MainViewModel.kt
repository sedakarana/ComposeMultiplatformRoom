package com.sedakarana.todo.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.sedakarana.todo.data.entity.Task
import com.sedakarana.todo.data.repo.TaskRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class MainViewModel(var taskRepository: TaskRepository) : ViewModel() {
    var taskList = MutableStateFlow<List<Task>>(listOf())

    init {
        tasks()
    }

    fun delete(taskId: Int) {
        CoroutineScope(Dispatchers.Main).launch {
            taskRepository.delete(taskId)
            tasks()
        }
    }

    fun tasks() {
        CoroutineScope(Dispatchers.Main).launch {
            taskList.value = taskRepository.loadTask()
        }
    }
    fun update(task: Task) {
        CoroutineScope(Dispatchers.Main).launch {
            taskRepository.update(task.id,task.title,task.isCompleted)
            tasks()
        }
    }

    fun search(search: String) {
        CoroutineScope(Dispatchers.Main).launch {
            taskList.value = taskRepository.search(search)
        }
    }
}