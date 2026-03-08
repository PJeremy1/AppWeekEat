package com.example.myapp.domain.usecase

import com.example.myapp.domain.model.Address
import com.example.myapp.domain.repository.AddressRepository
import kotlinx.coroutines.flow.Flow

class ListAddressUseCase (val addressRepository: AddressRepository) {
    operator fun invoke(): Flow<List<Address>> {
        return addressRepository.list()
    }
}