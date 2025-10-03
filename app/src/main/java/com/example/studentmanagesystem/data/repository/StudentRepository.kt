package com.example.studentmanagesystem.data.repository

import androidx.lifecycle.LiveData
import com.example.studentmanagesystem.data.dao.StudentDao
import com.example.studentmanagesystem.data.entity.Student

class StudentRepository(private val dao: StudentDao) {

    fun getAllStudents(): LiveData<List<Student>> = dao.getAllStudents()

    fun getStudentsByClass(classId: Int): LiveData<List<Student>> = dao.getStudentsByClass(classId)

    suspend fun insert(student: Student) = dao.insert(student)

    suspend fun update(student: Student) = dao.update(student)

    suspend fun delete(student: Student) = dao.delete(student)

    suspend fun countStudentsInClass(classId: Int): Int = dao.countStudentsInClass(classId)
}
