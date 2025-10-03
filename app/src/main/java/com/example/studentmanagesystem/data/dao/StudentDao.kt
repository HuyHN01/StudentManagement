package com.example.studentmanagesystem.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.studentmanagesystem.data.entity.Student

@Dao
interface StudentDao {
    @Insert(onConflict = OnConflictStrategy.ABORT) // tránh trùng mã số sinh viên
    suspend fun insert(student: Student)

    @Update
    suspend fun update(student: Student)

    @Delete
    suspend fun delete(student: Student)

    @Query("SELECT * FROM students ORDER BY studentName ASC")
    fun getAllStudents(): LiveData<List<Student>>

    @Query("SELECT * FROM students WHERE classId = :classId ORDER BY studentName ASC")
    fun getStudentsByClass(classId: Int): LiveData<List<Student>>

    @Query("SELECT COUNT(*) FROM students WHERE classId = :classId")
    suspend fun countStudentsInClass(classId: Int): Int
}
