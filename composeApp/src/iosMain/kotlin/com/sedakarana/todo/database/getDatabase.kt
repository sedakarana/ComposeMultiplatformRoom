package com.sedakarana.todo.database

import androidx.room.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import com.sedakarana.todo.room.Database
import platform.Foundation.NSHomeDirectory

fun getDatabase(): Database {
    val dbFile = NSHomeDirectory() + "/task.db"
    return Room.databaseBuilder<Database>(
        name = dbFile,
        factory = { Database::class.instantiateImpl() }
    ).setDriver(BundledSQLiteDriver()).build()
}