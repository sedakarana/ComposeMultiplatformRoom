package com.sedakarana.todo.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.sedakarana.todo.data.repo.TaskRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class DetailViewModel(var taskRepository: TaskRepository) : ViewModel() {
    var closeStatus = MutableStateFlow(false)

    fun update(id: Int, title: String, status: Boolean) {
        CoroutineScope(Dispatchers.Main).launch {
            taskRepository.update(id, title, status)
            closeStatus.value=true
        }
    }
}