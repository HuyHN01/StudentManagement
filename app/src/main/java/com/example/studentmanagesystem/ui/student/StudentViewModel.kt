package com.example.studentmanagesystem.ui.student

import android.app.Application
import androidx.lifecycle.*
import com.example.studentmanagesystem.data.database.AppDatabase
import com.example.studentmanagesystem.data.entity.Student
import com.example.studentmanagesystem.data.repository.StudentRepository
import kotlinx.coroutines.launch

class StudentViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: StudentRepository
    val allStudents: LiveData<List<Student>>

    init {
        val dao = AppDatabase.getDatabase(application).studentDao()
        repository = StudentRepository(dao)
        allStudents = repository.getAllStudents()
    }

    fun insert(student: Student) = viewModelScope.launch {
        repository.insert(student)
    }

    fun update(student: Student) = viewModelScope.launch {
        repository.update(student)
    }

    fun delete(student: Student) = viewModelScope.launch {
        repository.delete(student)
    }

    fun getStudentsByClass(classId: Int): LiveData<List<Student>> = repository.getStudentsByClass(classId)
}
