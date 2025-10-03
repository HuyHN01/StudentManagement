package com.example.studentmanagesystem.ui.login

import android.app.Application
import androidx.lifecycle.*
import com.example.studentmanagesystem.data.database.AppDatabase
import com.example.studentmanagesystem.data.repository.UserRepository
import kotlinx.coroutines.launch

class LoginViewModel(application: Application) : AndroidViewModel(application) {

    private val userDao = AppDatabase.getDatabase(application).userDao()
    private val repository = UserRepository(userDao)

    private val _loginResult = MutableLiveData<Boolean>()
    val loginResult: LiveData<Boolean> get() = _loginResult

    fun login(username: String, password: String) {
        viewModelScope.launch {
            val user = repository.login(username, password)
            _loginResult.postValue(user != null)
        }
    }
}
