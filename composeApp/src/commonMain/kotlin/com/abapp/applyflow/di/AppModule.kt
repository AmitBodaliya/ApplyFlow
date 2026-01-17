package com.abapp.applyflow.di

import com.russhwolf.settings.Settings
import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration
import org.koin.dsl.module
import com.abapp.applyflow.api.createHttpClient
import com.abapp.applyflow.provideSettings
import com.abapp.applyflow.utils.AppPreferences
import com.abapp.applyflow.viewmodel.AppViewModel


//init di
fun initKoin(appDeclaration: KoinAppDeclaration = {}) =
    startKoin {
        appDeclaration()
        modules(
            appModule
        )
    }



val appModule = module {


    single<Settings> {
        provideSettings()
    }

    //app preferences
    single { AppPreferences(get()) }

    //app preferences
    single { AppViewModel() }

    //http client
    single { createHttpClient(get()) }


}
