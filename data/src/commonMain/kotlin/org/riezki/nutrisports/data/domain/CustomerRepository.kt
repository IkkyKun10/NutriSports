package org.riezki.nutrisports.data.domain

import dev.gitlive.firebase.auth.FirebaseUser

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
}