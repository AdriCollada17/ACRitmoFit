package com.example.acritmofit.presentation.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class RegisterScreenViewModel : ViewModel() {
    private val _email = MutableStateFlow("")
    val email: StateFlow<String> = _email
    private val _name = MutableStateFlow("")
    val name: StateFlow<String> = _name
    private val _user = MutableStateFlow("")
    val user: StateFlow<String> = _user
    private val _pw = MutableStateFlow("")
    val pw: StateFlow<String> = _pw
    private val _pw2 = MutableStateFlow("")
    val pw2: StateFlow<String> = _pw2


    fun setEmail(email: String) {
        _email.value = email
    }

    fun setName(name: String) {
        _name.value = name
    }

    fun setUser(user: String) {
        _user.value = user
    }

    fun setPw(pw: String) {
        _pw.value = pw
    }

    fun setPw2(pw2: String) {
        _pw2.value = pw2
    }
}