package org.riezki.nutrisports.profile

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.flowWithLifecycle
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.riezki.nutrisports.data.domain.CustomerRepository
import org.riezki.nutrisports.shared.domain.Country
import org.riezki.nutrisports.shared.domain.Customer
import org.riezki.nutrisports.shared.domain.PhoneNumber
import org.riezki.nutrisports.shared.utils.RequestState

/**
 * @author riezky maisyar
 */

data class ProfileScreenState(
    val id: String = "",
    val firstName: String = "",
    val lastName: String = "",
    val email: String = "",
    val city: String? = null,
    val postalCode: Int? = null,
    val address: String? = null,
    val country: Country = Country.Serbia,
    val phoneNumber: PhoneNumber? = null,
)

class ProfileScreenVIewModel(
    private val customerRepository: CustomerRepository
) : ViewModel() {
    private val _state = MutableStateFlow(ProfileScreenState())
    val state = _state.asStateFlow()

    var screenReady: RequestState<Unit> by mutableStateOf(RequestState.Loading)

    val isFormValid: Boolean
        get() = with(state.value) {
            firstName.length in 3..50 &&
                    lastName.length in 3..50 &&
                    city?.length in 3..50 &&
                    postalCode != null || postalCode?.toString()?.length in 3..8 &&
                    address?.length in 3..50 &&
                    phoneNumber?.number?.length in 5..30
        }

    init {
        customerRepository
            .readCustomerFlow()
//            .flowOn(Dispatchers.IO)
            .onEach { result ->
                if (result.isSuccess()) {
                    val data = result.getSuccessData()
                    _state.update {
                        it.copy(
                            id = data.id,
                            firstName = data.firstName,
                            lastName = data.lastName,
                            email = data.email,
                            city = data.city,
                            postalCode = data.postalCode,
                            address = data.address,
                            phoneNumber = data.phoneNumber,
                            country = Country.entries.firstOrNull { country ->
                                country.dialCode == data.phoneNumber?.dialCode
                            } ?: Country.Serbia
                        )
                    }
                    screenReady = RequestState.Success(Unit)
                } else if (result.isError()) {
                    screenReady = RequestState.Error(result.getErrorMessage())
                }
            }
            .launchIn(viewModelScope)
    }

    fun updateFirstName(firstName: String) {
        _state.update { it.copy(firstName = firstName) }
    }

    fun updateLastName(lastName: String) {
        _state.update { it.copy(lastName = lastName) }
    }

    fun updateEmail(email: String) {
        _state.update { it.copy(email = email) }
    }

    fun updateCity(city: String?) {
        _state.update { it.copy(city = city) }
    }

    fun updatePostalCode(postalCode: Int?) {
        _state.update { it.copy(postalCode = postalCode) }
    }

    fun updateAddress(address: String?) {
        _state.update { it.copy(address = address) }
    }

    fun updateCountry(country: Country) {
        _state.update {
            it.copy(
                country = country,
                phoneNumber = it.phoneNumber?.copy(dialCode = country.dialCode)
            )
        }
    }

    fun updateNumberPhone(number: String) {
        _state.update {
            it.copy(
                phoneNumber = PhoneNumber(
                    dialCode = it.country.dialCode,
                    number = number
                )
            )
        }
    }

    fun updateCustomer(onSuccess: () -> Unit, onError: (String) -> Unit) {
        viewModelScope.launch {
            val currentState = state.value
            customerRepository.updateCustomer(
                customer = Customer(
                    id = currentState.id,
                    firstName = currentState.firstName,
                    lastName = currentState.lastName,
                    email = currentState.email,
                    city = currentState.city,
                    postalCode = currentState.postalCode,
                    address = currentState.address,
                    phoneNumber = currentState.phoneNumber,
                ),
                onSuccess = onSuccess,
                onError = onError
            )
        }
    }
}