package com.example.acritmofit.domain.usecase

import com.example.acritmofit.data.model.Ejercicio
import com.example.acritmofit.data.repository.EjercicioRepository

class AddEjercicioUseCase(val ejercicioRepository: EjercicioRepository) {
    suspend operator fun invoke(ejercicio: Ejercicio): Boolean {
        return ejercicioRepository.save(ejercicio)
    }
}