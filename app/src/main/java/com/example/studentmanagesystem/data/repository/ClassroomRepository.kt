package com.example.studentmanagesystem.data.repository

import androidx.lifecycle.LiveData
import com.example.studentmanagesystem.data.dao.ClassroomDao
import com.example.studentmanagesystem.data.entity.Classroom

class ClassroomRepository(private val dao: ClassroomDao) {

    fun getAllClassrooms(): LiveData<List<Classroom>> = dao.getAllClassrooms()

    suspend fun insert(classroom: Classroom) = dao.insert(classroom)

    suspend fun update(classroom: Classroom) = dao.update(classroom)

    suspend fun delete(classroom: Classroom) = dao.delete(classroom)
}
