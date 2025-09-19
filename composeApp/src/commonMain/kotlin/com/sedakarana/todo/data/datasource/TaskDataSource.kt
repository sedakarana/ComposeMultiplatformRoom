package com.sedakarana.todo.data.datasource

import com.sedakarana.todo.data.entity.Task
import com.sedakarana.todo.room.Database
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.withContext

class  TaskDataSource(var database: Database) {

    suspend fun save(title: String, status: Boolean) {
        val task = Task(0, title, status)
        database.getTaskDao().insertTask(task)
    }

    suspend fun update(id: Int, title: String, status: Boolean) {
        val task = Task(id, title, status)
        database.getTaskDao().updateTask(task)
    }

    suspend fun delete(id: Int) {
        val task = Task(id, "", false)
        database.getTaskDao().deleteTask(task)
    }

    suspend fun loadTask(): List<Task> = withContext(Dispatchers.IO) {
        return@withContext database.getTaskDao().getAllTasks()
    }

    suspend fun search(searchKey: String): List<Task> = withContext(Dispatchers.IO) {
        return@withContext database.getTaskDao().search(searchKey)
    }
}