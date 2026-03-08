package com.example.myapp.domain.usecase

import com.example.myapp.domain.model.Address
import com.example.myapp.domain.repository.AddressRepository

class UpdateAddressUseCase (val addressRepository: AddressRepository) {
    suspend operator fun invoke(address: Address): Boolean {
        return addressRepository.update(address)
    }
}