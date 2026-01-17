package com.abapp.applyflow


import androidx.compose.ui.window.ComposeUIViewController
import platform.UIKit.UIViewController
import com.abapp.applyflow.di.initKoin



fun MainViewController(): UIViewController = ComposeUIViewController(
    configure = {
        initKoin()
    }
) {
    App()
}
