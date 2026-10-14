package org.riezki.nutrisports.data.domain

import dev.gitlive.firebase.auth.FirebaseUser
import kotlinx.coroutines.flow.Flow
import org.riezki.nutrisports.shared.domain.Customer
import org.riezki.nutrisports.shared.utils.RequestState

/**
 * @author riezky maisyar
 */

interface CustomerRepository {
    fun getCurrentUserId() : String?
    suspend fun createCustomer(
        user: FirebaseUser?,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    )

    fun readCustomerFlow() : Flow<RequestState<Customer>>
    suspend fun updateCustomer(
        customer: Customer,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    )

    suspend fun signout() : RequestState<Unit>
}