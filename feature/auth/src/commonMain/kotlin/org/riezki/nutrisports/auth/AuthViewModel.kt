package org.riezki.nutrisports.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.gitlive.firebase.auth.FirebaseUser
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import org.riezki.nutrisports.data.domain.CustomerRepository

/**
 * @author riezky maisyar
 */

class AuthViewModel(
    private val customerRepository: CustomerRepository
) : ViewModel() {
    fun createCustomer(
        user: FirebaseUser?,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        viewModelScope.launch(Dispatchers.IO) {
            customerRepository.createCustomer(user, onSuccess, onError)
        }
    }
}