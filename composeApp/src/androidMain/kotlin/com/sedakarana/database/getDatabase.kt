package com.sedakarana.todo.database

import android.content.Context
import androidx.room.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import com.sedakarana.todo.room.Database

fun getDatabase(context: Context): Database {
    val dbFile = context.getDatabasePath("task.db")
    return Room.databaseBuilder<Database>(
        context = context.applicationContext,
        name = dbFile.absolutePath
    ).setDriver(BundledSQLiteDriver()).build()
}