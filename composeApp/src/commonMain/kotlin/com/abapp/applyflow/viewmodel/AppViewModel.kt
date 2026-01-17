package com.abapp.applyflow.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import cafe.adriel.voyager.core.model.ScreenModel
import com.abapp.applyflow.file.PlatformFile
import com.abapp.applyflow.model.EmailTemplate
import com.abapp.applyflow.ui.route.ScreenType


class AppViewModel() : ScreenModel {



    //tab
    var selectedScreenType by mutableStateOf(ScreenType.CLIPBOARD)
        private set

    fun selectScreen(screen: ScreenType) {
        selectedScreenType = screen
    }



    //mailer
    var currentStep by mutableStateOf(1)
        private set

    fun incrementCurrentStep(){
        currentStep++
    }

    fun setCurrentStep(step: Int){
        currentStep = step
    }


    var fromMail by mutableStateOf("")
        private set
    var toMail by mutableStateOf("")
        private set
    var mailTemplate by mutableStateOf<EmailTemplate?>(null)
        private set
    var resume by mutableStateOf<PlatformFile?>(null)
        private set


    fun setFromMail(it: String){
        fromMail = it
    }

    fun setToMail(it: String){
        toMail = it
    }

    fun setMailTemplate(it: EmailTemplate){
        mailTemplate = it
    }

    fun setResume(it: PlatformFile){
        resume = it
    }



}
