package com.example.acritmofit.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.acritmofit.data.model.Ejercicio
import com.example.acritmofit.domain.usecase.AddEjercicioUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CreateEjercicioViewModel(val addEjercicioUseCase: AddEjercicioUseCase) : ViewModel() {

    private val _ejercicio = MutableStateFlow<Ejercicio>(
        Ejercicio("", "", "","")
    )
    val task: StateFlow<Ejercicio> = _ejercicio

    fun setNombre(nombre: String) {
        _ejercicio.value = _ejercicio.value.copy(nombre = nombre)
    }

    fun setDescripcion(descripcion: String) {
        _ejercicio.value = _ejercicio.value.copy(descripcion = descripcion)
    }

    fun setMusculo(musculo: String) {
        _ejercicio.value = _ejercicio.value.copy(musculo = musculo)
    }

    fun setRepeticiones(repeticiones: String) {
        _ejercicio.value = _ejercicio.value.copy(repeticiones = repeticiones)
    }

    fun save() {
        viewModelScope.launch {
            addEjercicioUseCase(task.value)
        }
    }
}