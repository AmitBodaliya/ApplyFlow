package com.abapp.applyflow.ui.route

import applyflow.composeapp.generated.resources.Res
import applyflow.composeapp.generated.resources.ic_email
import applyflow.composeapp.generated.resources.ic_home
import applyflow.composeapp.generated.resources.ic_menu
import org.jetbrains.compose.resources.DrawableResource

sealed class Screen(
    val route: String,
    val title: String,
    val tabTitle: String,
    val icon: DrawableResource
) {
    object ClipBoard : Screen("clipboard", "Clipboard", "Clipboard", Res.drawable.ic_home)
    object Mailer : Screen("mailer", "Mailer", "Mailer", Res.drawable.ic_email)
    object Setting : Screen("setting", "Setting", "Setting", Res.drawable.ic_menu)
}

enum class ScreenType {
    CLIPBOARD, MAILER, SETTING
}

