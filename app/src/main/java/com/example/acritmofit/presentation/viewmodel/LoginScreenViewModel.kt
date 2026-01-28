package com.example.acritmofit.presentation.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class LoginScreenViewModel : ViewModel() {
    // var username by remember{ mutableStateOf("") }
    private val _user = MutableStateFlow("")
    val user: StateFlow<String> = _user

    private val _pw = MutableStateFlow("")
    val pw: StateFlow<String> = _pw


    fun setUser(user: String) {
        _user.value = user
    }

    fun setPw(pw: String) {
        _pw.value = pw
    }
}
