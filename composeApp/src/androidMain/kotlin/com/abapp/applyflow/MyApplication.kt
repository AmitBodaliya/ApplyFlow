package com.abapp.applyflow

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import com.abapp.applyflow.di.initKoin

class MyApplication : Application() {


    override fun onCreate() {
        super.onCreate()
        initContext(this)


        //di
        initKoin {
            androidLogger()
            androidContext(this@MyApplication)
        }


    }

}
