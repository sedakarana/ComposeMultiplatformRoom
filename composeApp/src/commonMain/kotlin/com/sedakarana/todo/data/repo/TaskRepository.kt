package com.sedakarana.todo.data.repo

import com.sedakarana.todo.data.datasource.TaskDataSource
import com.sedakarana.todo.data.entity.Task

class TaskRepository(var taskDataSource: TaskDataSource) {

    suspend fun save(title: String, status: Boolean) = taskDataSource.save(title, status)

    suspend fun update(id: Int, title: String, status: Boolean) =
        taskDataSource.update(id, title, status)

    suspend fun delete(id: Int) = taskDataSource.delete(id)

    suspend fun loadTask(): List<Task> = taskDataSource.loadTask()

    suspend fun search(searchKey: String): List<Task> = taskDataSource.search(searchKey)
}