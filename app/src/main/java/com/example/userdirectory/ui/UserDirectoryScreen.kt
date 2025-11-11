package com.example.userdirectory.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import com.example.userdirectory.data.local.UserEntity

@Composable
fun UserDirectoryScreen(vm: UserViewModel) {
    val list by vm.users.collectAsState()
    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text("User Directory") }) }
    ) { padding ->
        Column(Modifier.padding(padding)) {
            SearchBar(vm::onQueryChange)
            UserList(list)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchBar(onQueryChanged: (String) -> Unit) {
    var text = remember { mutableStateOf(TextFieldValue("")) }
    TextField(
        value = text.value,
        onValueChange = {
            text.value = it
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
