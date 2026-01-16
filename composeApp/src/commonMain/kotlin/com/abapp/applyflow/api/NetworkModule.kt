package com.abapp.applyflow.api

import com.abapp.applyflow.utils.AppPreferences
import io.ktor.client.*

expect fun createHttpClient(appPreferences: AppPreferences): HttpClient
