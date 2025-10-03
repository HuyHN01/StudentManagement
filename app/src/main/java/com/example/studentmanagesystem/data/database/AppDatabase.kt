package com.example.studentmanagesystem.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.studentmanagesystem.data.entity.User
import com.example.studentmanagesystem.data.dao.UserDao
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import com.example.studentmanagesystem.data.dao.ClassroomDao
import com.example.studentmanagesystem.data.dao.StudentDao
import com.example.studentmanagesystem.data.entity.Classroom
import com.example.studentmanagesystem.data.entity.Student

@Database(
    entities = [User::class, Classroom::class, Student::class],
    version = 3,
    exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun classroomDao(): ClassroomDao

    abstract fun studentDao(): StudentDao
    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "student_manager_db"
                )
                    .fallbackToDestructiveMigration(true)
                    .build()
                INSTANCE = instance

                instance.populateInitialData()
                instance
            }
        }
    }

    private fun populateInitialData() {
        CoroutineScope(Dispatchers.IO).launch {
            if (userDao().login("admin", "admin") == null) {
                userDao().insertUser(User(username = "admin", password = "admin"))
            }
        }
    }
}
