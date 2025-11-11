package com.example.userdirectory

import android.app.Application

class UserDirectoryApp : Application() {
    lateinit var module: AppModule
        private set

    override fun onCreate() {
        super.onCreate()
        module = AppModule(this)
    }
}
