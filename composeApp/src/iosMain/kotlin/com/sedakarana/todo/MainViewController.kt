package com.sedakarana.todo

import androidx.compose.ui.window.ComposeUIViewController
import com.sedakarana.todo.di.initializeKoin


fun MainViewController() = ComposeUIViewController(
    configure = {
        initializeKoin()
    }
) {
    App()
}