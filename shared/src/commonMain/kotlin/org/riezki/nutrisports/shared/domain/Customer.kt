package org.riezki.nutrisports.shared.domain

import kotlinx.serialization.Serializable
import kotlinx.serialization.Serializer

/**
 * @author riezky maisyar
 */

@Serializable
data class Customer(
    val id: String,
    val firstName: String,
    val lastName: String,
    val email: String,
    val city: String? = null,
    val postalCode: Int? = null,
    val address: String? = null,
    val phoneNumber: PhoneNumber? = null,
    val cart: List<CartItem> = emptyList()
)

@Serializable
data class PhoneNumber(
    val dialCode: Int,
    val number: String
)
