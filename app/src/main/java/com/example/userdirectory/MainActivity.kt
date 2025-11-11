package com.example.userdirectory

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.userdirectory.ui.UserDirectoryScreen
import com.example.userdirectory.ui.UserViewModel
import com.example.userdirectory.ui.UserViewModelFactory
import com.example.userdirectory.ui.theme.UserDirectoryTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val app = application as UserDirectoryApp
        val factory = UserViewModelFactory(app.module.userRepository)

        setContent {
            UserDirectoryTheme {
                val vm: UserViewModel = viewModel(factory = factory)
                UserDirectoryScreen(vm)
            }
        }
    }
}
