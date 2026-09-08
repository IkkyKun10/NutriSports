package org.riezki.nutrisports.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.riezki.nutrisports.data.domain.CustomerRepository

/**
 * @author riezky maisyar
 */

class HomeGraphViewModel(
    private val customerRepository: CustomerRepository
) : ViewModel() {

    fun onSignOut(
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        viewModelScope.launch {
            val result = withContext(Dispatchers.IO) {
                customerRepository.signout()
            }

            if (result.isSuccess()) {
                onSuccess.invoke()
            } else if (result.isError()) {
                onError(result.getErrorMessage())
            }
        }
    }
}