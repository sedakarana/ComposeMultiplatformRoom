package com.sedakarana.todo.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.sedakarana.todo.data.entity.Task
import com.sedakarana.todo.data.repo.TaskRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class AddViewModel(var taskRepository: TaskRepository) : ViewModel() {
    var closeStatus = MutableStateFlow(false)
    fun save(title: String, status: Boolean) {
        CoroutineScope(Dispatchers.Main).launch {
            taskRepository.save(title, status)
            closeStatus.value = true
        }
    }
}