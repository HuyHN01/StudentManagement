package com.example.studentmanagesystem.ui.classroom

import android.app.Application
import androidx.lifecycle.*
import com.example.studentmanagesystem.data.database.AppDatabase
import com.example.studentmanagesystem.data.entity.Classroom
import com.example.studentmanagesystem.data.repository.ClassroomRepository
import kotlinx.coroutines.launch

class ClassroomViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ClassroomRepository

    val allClassrooms: LiveData<List<Classroom>>

    init {
        val dao = AppDatabase.getDatabase(application).classroomDao()
        repository = ClassroomRepository(dao)
        allClassrooms = repository.getAllClassrooms()
    }

    fun insert(classroom: Classroom) = viewModelScope.launch {
        repository.insert(classroom)
    }

    fun update(classroom: Classroom) = viewModelScope.launch {
        repository.update(classroom)
    }

    fun delete(classroom: Classroom) = viewModelScope.launch {
        repository.delete(classroom)
    }
}
