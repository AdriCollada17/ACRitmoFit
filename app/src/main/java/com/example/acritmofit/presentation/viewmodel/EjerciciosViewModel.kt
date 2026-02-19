package com.example.acritmofit.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.acritmofit.data.model.Ejercicio
import com.example.acritmofit.domain.usecase.AddEjercicioUseCase
import com.example.acritmofit.domain.usecase.DeleteEjercicioUseCase
import com.example.acritmofit.domain.usecase.GetEjercicioUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
class EjerciciosViewModel(
        private val getEjercicioUseCase: GetEjercicioUseCase,
        private val deleteEjercicioUseCase: DeleteEjercicioUseCase,
        private val addEjercicioUseCase: AddEjercicioUseCase
) : ViewModel() {
    private var _ejercicio = getEjercicioUseCase()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val tasks: StateFlow<List<Ejercicio>> = _ejercicio

    fun removeEjercicio(nombre: String) {
        viewModelScope.launch {

            deleteEjercicioUseCase(nombre)
        }
    }
}
