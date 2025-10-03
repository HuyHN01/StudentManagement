package com.example.studentmanagesystem.data.repository

import com.example.studentmanagesystem.data.dao.UserDao
import com.example.studentmanagesystem.data.entity.User

class UserRepository(private val userDao: UserDao) {

    suspend fun login(username: String, password: String): User? {
        return userDao.login(username, password)
    }

    suspend fun insertUser(user: User) {
        userDao.insertUser(user)
    }
}
