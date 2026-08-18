package org.riezki.nutrisports.shared.domain

/**
 * @author riezky maisyar
 */

data class Customer(
    val id: String,
    val firstname: String,
    val lastname: String,
    val email: String,
    val city: String? = null,
    val postalCode: Int? = null,
    val address: String? = null,
    val phoneNumber: PhoneNumber? = null,
    val cart: List<CartItem> = emptyList()
)

data class PhoneNumber(
    val dialCode: Int,
    val number: String
)
