package com.example.acritmofit.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.acritmofit.data.model.Ejercicio
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class UpdateEjercicioViewModel: ViewModel() {
    private val _task = MutableStateFlow(Ejercicio(nombre = "", descripcion = "", musculo = "", repeticiones = ""))
    val task: StateFlow<Ejercicio> = _task.asStateFlow()


    fun loadEjercicio(ejercicio: Ejercicio) {
        _task.value = ejercicio
    }


    fun setNombre(nombre: String) {
        _task.update { it.copy(nombre = nombre) }
    }

    fun setDescripcion(descripcion: String) {
        _task.update { it.copy(descripcion = descripcion) }
    }

    fun setMusculo(musculo: String) {
        _task.update { it.copy(musculo = musculo) }
    }

    fun setRepeticiones(repeticiones: String) {
        _task.update { it.copy(repeticiones = repeticiones) }
    }

    fun save() {

    }
}