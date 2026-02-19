package com.example.acritmofit.di

import com.example.acritmofit.data.model.Ejercicio
import com.example.acritmofit.data.repository.EjercicioRepository
import com.example.acritmofit.domain.usecase.AddEjercicioUseCase
import com.example.acritmofit.domain.usecase.DeleteEjercicioUseCase
import com.example.acritmofit.domain.usecase.GetEjercicioUseCase
import com.example.acritmofit.presentation.viewmodel.CreateEjercicioViewModel
import com.example.acritmofit.presentation.viewmodel.EjerciciosViewModel
import com.example.acritmofit.presentation.viewmodel.LoginScreenViewModel
import com.example.acritmofit.presentation.viewmodel.UpdateEjercicioViewModel
import com.google.firebase.firestore.FirebaseFirestore
import org.koin.dsl.module
import com.example.acritmofit.presentation.viewmodel.RegisterScreenViewModel
import org.koin.core.module.dsl.viewModel


val appModule = module {
    single { FirebaseFirestore.getInstance() }

    single { EjercicioRepository(get()) }

    factory { GetEjercicioUseCase(get()) }
    factory { DeleteEjercicioUseCase(get()) }
    factory { AddEjercicioUseCase(get()) }

    viewModel { CreateEjercicioViewModel(get()) }
    viewModel { EjerciciosViewModel(get(), get(), get()) }
    viewModel { LoginScreenViewModel() }
    viewModel { UpdateEjercicioViewModel() }
    viewModel { RegisterScreenViewModel() }
}