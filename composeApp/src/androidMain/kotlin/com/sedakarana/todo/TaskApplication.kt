package com.sedakarana.todo

import android.app.Application
import com.sedakarana.todo.di.initializeKoin
import org.koin.android.ext.koin.androidContext

class TaskApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        initializeKoin{
            androidContext(this@TaskApplication)
        }
    }
}