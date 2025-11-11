package com.example.userdirectory.domain

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import com.example.userdirectory.data.local.UserDao
import com.example.userdirectory.data.local.UserEntity
import com.example.userdirectory.data.remote.RetrofitInstance
import com.example.userdirectory.data.toEntity

class UserRepository(
    private val userDao: UserDao,
    private val ioDispatcher: CoroutineDispatcher
) {
    fun users(): Flow<List<UserEntity>> = userDao.getAllUsers()

    fun search(q: String): Flow<List<UserEntity>> =
        if (q.isBlank()) userDao.getAllUsers() else userDao.searchUsers(q)

    suspend fun refresh() = withContext(ioDispatcher) {
        runCatching {
            val remote = RetrofitInstance.api.getUsers()
            userDao.insertAll(remote.map { it.toEntity() })
        }
    }
}
