package com.example.acritmofit.domain.usecase

import com.example.acritmofit.data.model.Ejercicio
import com.example.acritmofit.data.repository.EjercicioRepository
import kotlinx.coroutines.flow.Flow

class GetEjercicioUseCase(private val ejercicioRepository: EjercicioRepository) {
    operator fun invoke(): Flow<List<Ejercicio>> {
        return ejercicioRepository.list()
    }
}