package com.example.myapp.domain.repository

import com.example.myapp.domain.model.Address
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import kotlin.jvm.java

class AddressRepository(val firestore: FirebaseFirestore) {
    private val addressesCollection = firestore.collection("addresses")

    // obtener id de dirección.
    suspend fun getById(id: String): Address? {
        return try {
            val documentSnapshot = addressesCollection.document(id).get().await()
            documentSnapshot.toObject(Address::class.java)
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    // listar direcciones.
    fun list(): Flow<List<Address>> {
        return callbackFlow {
            val listener = addressesCollection.addSnapshotListener { snapshots, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }

                val items = snapshots?.documents?.mapNotNull { doc ->
                    doc.toObject(Address::class.java)?.copy(id = doc.id)
                } ?: emptyList()

                trySend(items)
            }

            awaitClose { listener.remove() }
        }
    }

    // guardar dirección.
    suspend fun save(address: Address): Boolean {
        return try {
            if (address.id.isEmpty() || address.id == "0") {
                addressesCollection.add(address).await()
            } else {
                addressesCollection.document(address.id).set(address).await()
            }
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    // actualizar dirección.
    suspend fun update(address: Address): Boolean {
        return try {
            addressesCollection.document(address.id).update(
                "name", address.name,
                "street", address.street,
                "city", address.city,
                "number", address.number,
            ).await()
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    // borrar dirección.
    suspend fun delete(id: String): Boolean {
        return try {
            addressesCollection.document(id).delete().await()
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }
}