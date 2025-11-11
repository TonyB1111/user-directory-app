package com.example.userdirectory

import android.app.Application
import androidx.room.Room
import kotlinx.coroutines.Dispatchers
import com.example.userdirectory.data.local.AppDatabase
import com.example.userdirectory.domain.UserRepository

class AppModule(app: Application) {
    val db: AppDatabase = Room.databaseBuilder(
        app,
        AppDatabase::class.java,
        "user_directory.db"
    ).fallbackToDestructiveMigration().build()

    val userRepository = UserRepository(
        userDao = db.userDao(),
        ioDispatcher = Dispatchers.IO
    )
}
