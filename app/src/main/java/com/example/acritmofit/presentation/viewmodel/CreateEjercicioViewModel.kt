package com.example.acritmofit.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.example.acritmofit.data.model.Ejercicio
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class CreateEjercicioViewModel : ViewModel() {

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

    }
}