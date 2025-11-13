@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.example.userdirectory.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import com.example.userdirectory.data.local.UserEntity

@Composable
fun UserDirectoryScreen(vm: UserViewModel) {
    val list by vm.users.collectAsState()
    val refreshState by vm.refreshState.collectAsState()

    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text("User Directory") }) }
    ) { padding ->
        Column(Modifier.padding(padding)) {

            if (refreshState is RefreshState.Error) {
                OfflineMessage()
            }

            SearchBar(vm::onQueryChange)
            UserList(list)
        }
    }
}

@Composable
fun SearchBar(onQueryChanged: (String) -> Unit) {
    var text by remember { mutableStateOf(TextFieldValue("")) }

    TextField(
        value = text,
        onValueChange = {
            text = it
            onQueryChanged(it.text)
        },
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        singleLine = true,
        placeholder = { Text("Search by name or email…") }
    )
}

@Composable
fun UserList(users: List<UserEntity>) {
    LazyColumn(Modifier.fillMaxSize()) {
        items(users, key = { it.id }) { user ->
            UserRow(user)
            Divider()
        }
    }
}

@Composable
fun UserRow(user: UserEntity) {
    Column(Modifier.padding(16.dp)) {
        Text(user.name, style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(2.dp))
        Text("ID: ${user.id}")
        Text(user.email)
        Text(user.phone)
    }
}

@Composable
fun OfflineMessage() {
    Text(
        text = "⚠️ Offline Mode: Showing cached data",
        color = MaterialTheme.colorScheme.error,
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp)
    )
}
