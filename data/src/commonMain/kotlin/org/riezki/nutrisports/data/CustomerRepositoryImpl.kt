package org.riezki.nutrisports.data

import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.auth.FirebaseUser
import dev.gitlive.firebase.auth.auth
import dev.gitlive.firebase.firestore.firestore
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.channelFlow
import kotlinx.coroutines.flow.collectLatest
import org.riezki.nutrisports.data.domain.CustomerRepository
import org.riezki.nutrisports.shared.domain.Customer
import org.riezki.nutrisports.shared.utils.RequestState

/**
 * @author riezky maisyar
 */

class CustomerRepositoryImpl : CustomerRepository {
    override fun getCurrentUserId(): String? {
        return Firebase.auth.currentUser?.uid
    }

    override suspend fun createCustomer(
        user: FirebaseUser?,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        try {
            if (user != null) {
                val customerCollection = Firebase.firestore.collection(collectionPath = "customer")
                val customer = Customer(
                    id = user.uid,
                    firstName = user.displayName?.split(" ")?.firstOrNull() ?: "Unknown",
                    lastName = user.displayName?.split(" ")?.lastOrNull() ?: "Unknown",
                    email = user.email ?: "Unknown"
                )
                val customerExist = customerCollection.document(user.uid).get().exists

                if (customerExist) {
                    onSuccess()
                } else {
                    customerCollection.document(user.uid).set(customer)
                    onSuccess()
                }
            } else {
                onError("User is null")
            }
        } catch (e: Exception) {
            println("createCustomer: Error while creating customer. ${e.message}")
            onError("Error while creating customer. ${e.message}")
        }
    }

    override fun readCustomerFlow(): Flow<RequestState<Customer>> = channelFlow {
        try {
            val userId = getCurrentUserId()
            if (userId != null) {
                val database = Firebase.firestore
                database.collection(collectionPath = "customer")
                    .document(userId)
                    .snapshots.collectLatest { document ->
                        if (document.exists) {
                            val privateDataDocument = database.collection("customer")
                                .document(userId)
                                .collection("privateData")
                                .document("role")
                                .get()

                            val customer = Customer(
                                id = document.id,
                                firstName = document.get("firstName"),
                                lastName = document.get("lastName"),
                                email = document.get("email"),
                                city = document.get("city"),
                                postalCode = document.get("postalCode"),
                                address = document.get("address"),
                                phoneNumber = document.get("phoneNumber"),
                                cart = document.get("cart"),
                            )

                            send(RequestState.Success(data = customer))
                        } else {
                            send(RequestState.Error("Customer document does not exist"))
                        }
                    }
            } else {
                send(RequestState.Error("User is not logged in"))
            }
        } catch (e: CancellationException) {
            send(RequestState.Error("Flow was cancelled. ${e.message}"))
        } catch (e: Exception) {
            send(RequestState.Error("Error while reading customer flow. ${e.message}"))
        }
    }

    override suspend fun updateCustomer(
        customer: Customer,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        try {
            val userId = getCurrentUserId()
            if (userId != null) {
                val firestore = Firebase.firestore
                val customerCollection = firestore.collection(collectionPath = "customer")

                val existingCustomer = customerCollection
                    .document(userId)
                    .get()

                if (existingCustomer.exists) {
                    customerCollection
                        .document(userId)
                        .updateFields {
                            "firstName" to customer.firstName
                            "lastName" to customer.lastName
                            "city" to customer.city
                            "postalCode" to customer.postalCode
                            "address" to customer.address
                            "phoneNumber" to customer.phoneNumber
                        }
                    onSuccess()
                } else {
                    onError("Customer document does not exist")
                }
            } else {
                onError("User is not logged in")
            }
        } catch (e: CancellationException) {
            onError("Coroutine was cancelled. ${e.message}")
        } catch (e: Exception) {
            onError("Error while updating a customer information ${e.message}")
        }
    }

    override suspend fun signout(): RequestState<Unit> {
        return try {
            Firebase.auth.signOut()
            RequestState.Success(data = Unit)
        } catch (e: Exception) {
            RequestState.Error("Error while signing out. ${e.message}")
        }
    }
}