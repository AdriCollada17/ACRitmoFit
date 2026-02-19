package com.example.acritmofit.domain.usecase

import com.example.acritmofit.data.repository.EjercicioRepository

class DeleteEjercicioUseCase(private val ejercicioRepository: EjercicioRepository) {
    suspend operator fun invoke(nombre: String): Boolean {
        return ejercicioRepository.delete(nombre)
    }
}