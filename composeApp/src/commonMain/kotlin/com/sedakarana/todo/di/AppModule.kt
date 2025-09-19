package com.sedakarana.todo.di

import com.sedakarana.todo.data.datasource.TaskDataSource
import com.sedakarana.todo.data.repo.TaskRepository
import com.sedakarana.todo.ui.viewmodel.AddViewModel
import com.sedakarana.todo.ui.viewmodel.DetailViewModel
import com.sedakarana.todo.ui.viewmodel.MainViewModel
import org.koin.compose.viewmodel.dsl.viewModel
import org.koin.core.context.startKoin
import org.koin.core.module.Module
import org.koin.dsl.KoinAppDeclaration
import org.koin.dsl.module

val appModule = module {
    single { TaskDataSource(get()) }
    single { TaskRepository(get()) }

    viewModel { MainViewModel(get()) }
    viewModel { DetailViewModel(get()) }
    viewModel { AddViewModel(get()) }
}

expect fun platformModule(): Module

fun initializeKoin(config: KoinAppDeclaration? = null) =
    startKoin {
        config?.invoke(this)
        modules(appModule, platformModule())
    }