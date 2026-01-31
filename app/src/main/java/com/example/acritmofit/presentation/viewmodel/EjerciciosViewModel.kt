package com.example.acritmofit.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.example.acritmofit.data.model.Ejercicio
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class EjerciciosViewModel : ViewModel() {
    private val _tasks = MutableStateFlow<List<Ejercicio>>(
        listOf(
            Ejercicio("Press inclinado", "Descripción 1", "Pecho", "4x10"),
            Ejercicio("Elevaciones laterales", "Descripción 2", "Hombro", "4x10"),
            Ejercicio("Jalón al pecho", "Descripción 3", "Espalda", "4x10"),
            Ejercicio("Sentadilla", "Descripción 4", "Piernas", "4x10"),
            Ejercicio("Curl de biceps", "Descripción 5", "Biceps", "4x10")
        )
    )
    val tasks: StateFlow<List<Ejercicio>> = _tasks

    fun removeEjercicio(nombre: String) {
        _tasks.value = _tasks.value.filter { it.nombre != nombre }
    }

}