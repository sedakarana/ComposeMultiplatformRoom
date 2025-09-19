package com.sedakarana.todo.di
import com.sedakarana.todo.database.getDatabase
import com.sedakarana.todo.room.Database
import org.koin.dsl.module

actual fun platformModule() = module {
    single<Database> { getDatabase(get()) }
}