package com.example.myapp.domain.usecase

import com.example.myapp.domain.model.Address
import com.example.myapp.domain.repository.AddressRepository

class GetAddressUseCase (val addressRepository: AddressRepository) {
    suspend operator fun invoke(id: String): Address? {
        return addressRepository.getById(id)
    }
}