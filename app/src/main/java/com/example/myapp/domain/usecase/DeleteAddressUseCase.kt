package com.example.myapp.domain.usecase

import com.example.myapp.domain.repository.AddressRepository

class DeleteAddressUseCase (val addressRepository: AddressRepository) {
    suspend operator fun invoke(id: String): Boolean {
        return addressRepository.delete(id)
    }
}