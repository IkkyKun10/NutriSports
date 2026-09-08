package org.riezki.nutrisports.data

import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.auth.FirebaseUser
import dev.gitlive.firebase.auth.auth
import dev.gitlive.firebase.firestore.firestore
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
                    firstname = user.displayName?.split(" ")?.firstOrNull() ?: "Unknown",
                    lastname = user.displayName?.split(" ")?.lastOrNull() ?: "Unknown",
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
            onError("Error while creating customer. ${e.message}")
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