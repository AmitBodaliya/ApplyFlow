package com.abapp.applyflow.utils

import com.russhwolf.settings.Settings

class AppPreferences(private val settings: Settings) {

    companion object {
        const val INTRO_DONE = "intro_done"
        const val IS_INTRO_DONE = "is_intro_Done"

        //login otp
        const val IS_OTP_LOGIN = "is_otp_login"
        const val IS_OTP_LOGIN_SKIP = "is_otp_login_skip"

        //login account
        const val IS_ACC_LOGIN = "is_acc_login"
        const val IS_ACC_LOGIN_SKIP = "is_acc_login_skip"
        
        //masjid 
        const val IS_MASJID_SELECTED = "is_masjid_selected"
        const val IS_MASJID_SELECTED_SKIP = "is_masjid_selected_skip"
        const val SELECTED_MASJID_ID = "selected_masjid_id"
        const val SELECTED_MASJID_NAME = "selected_masjid_name"

        //user data
        const val USER_ID = "user_id"
        const val USER_NAME = "user_name"
        const val USER_EMAIL = "user_email"
        const val USER_PHONE = "user_phone"
        const val USER_COUNTRY_NAME = "user_country_name"
        const val USER_COUNTRY_CODE = "user_country_code"
        const val USER_IS_IMAM = "user_is_imam"

        //auth
        const val IS_OTP_VERIFIED = "is_otp_verified"
        const val FIREBASE_TOKEN = "firebase_token"
        const val WEBSITE_TOKEN = "firebase_token"
        const val REFRESH_TOKEN = "refresh_token"
        const val FCM_TOKEN = "fcm_token"
        const val FCM_TOKEN_SYNCED = "fcm_token_sync"

        //permission
        const val NOTIFICATION_PERMISSION = "notification"
    }

    fun getWebsiteToken(): String {
        return getString(WEBSITE_TOKEN, "")
    }

    fun saveFcmToken(token: String) {
        putString(FCM_TOKEN, token)
    }


    //string
    fun putString(key: String, value: String) = settings.putString(key, value)
    fun getString(key: String, defaultValue: String = ""): String =
        settings.getString(key, defaultValue)


    //int
    fun putInt(key: String, value: Int) = settings.putInt(key, value)
    fun getInt(key: String, defaultValue: Int = 0): Int =
        settings.getInt(key, defaultValue)


    //boolean
    fun putBoolean(key: String, value: Boolean) = settings.putBoolean(key, value)
    fun getBoolean(key: String, defaultValue: Boolean = false): Boolean =
        settings.getBoolean(key, defaultValue)


    //basic
    fun remove(key: String) = settings.remove(key)
    fun clearAll() = settings.clear()
}
