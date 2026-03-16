package com.example.myapp.di

import com.example.myapp.domain.repository.AddressRepository
import com.example.myapp.domain.usecase.AddAddressUseCase
import com.example.myapp.domain.usecase.DeleteAddressUseCase
import com.example.myapp.domain.usecase.GetAddressUseCase
import com.example.myapp.domain.usecase.ListAddressUseCase
import com.example.myapp.domain.usecase.UpdateAddressUseCase
import com.example.myapp.presentation.viewmodel.AddAddressViewModel
import com.example.myapp.presentation.viewmodel.CarritoViewModel
import com.example.myapp.presentation.viewmodel.LoginScreenViewModel
import com.example.myapp.presentation.viewmodel.MasMenuViewModel
import com.example.myapp.presentation.viewmodel.PedirViewModel
import com.example.myapp.presentation.viewmodel.RegisterScreenViewModel
import com.example.myapp.presentation.viewmodel.UpdateAddressViewModel
import com.google.firebase.firestore.FirebaseFirestore
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single { FirebaseFirestore.getInstance() }
    single { AddressRepository(get()) }
    single { CarritoViewModel() }
    factory { AddAddressUseCase(get()) }
    factory { DeleteAddressUseCase(get()) }
    factory { GetAddressUseCase(get()) }
    factory { ListAddressUseCase(get()) }
    factory { UpdateAddressUseCase(get()) }
    viewModel { AddAddressViewModel(get()) }
    viewModel { LoginScreenViewModel() }
    viewModel { RegisterScreenViewModel() }
    viewModel { PedirViewModel(get(), get()) }
    viewModel { UpdateAddressViewModel(get(), get()) }
    viewModel { MasMenuViewModel() }
}