package com.abapp.applyflow.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import cafe.adriel.voyager.core.model.ScreenModel
import com.abapp.applyflow.ui.route.ScreenType


class AppViewModel() : ScreenModel {



    //tab
    var selectedScreenType by mutableStateOf(ScreenType.CLIPBOARD)
        private set

    fun selectScreen(screen: ScreenType) {
        selectedScreenType = screen
    }




}
