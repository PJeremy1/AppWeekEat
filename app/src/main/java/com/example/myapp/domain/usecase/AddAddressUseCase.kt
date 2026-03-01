package com.example.myapp.domain.usecase


import com.example.myapp.domain.model.Address

class AddAddressUseCase(val addressRepository: AddressRepository) {

    suspend operator fun invoke(address: Address): Boolean {
        return addressRepository.save(address)
    }
}