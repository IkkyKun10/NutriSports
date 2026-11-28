package org.riezki.nutrisports.admin_panel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import org.riezki.nutrisports.data.domain.AdminRepository
import org.riezki.nutrisports.shared.utils.RequestState
import kotlin.time.Duration.Companion.milliseconds

/**
 * @author riezky maisyar
 */

class AdminPanelViewModel(
    private val adminRepository: AdminRepository
) : ViewModel() {

    private val products = adminRepository.readLastTenProducts()
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5_000),
            RequestState.Loading
        )

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    fun onUpdateSearchQuery(query: String) {
        _searchQuery.update { query }
    }

    @OptIn(ExperimentalCoroutinesApi::class, FlowPreview::class)
    val filteredProducts = searchQuery
        .debounce(5000.milliseconds)
        .flatMapLatest { query ->
            if (query.isBlank()) {
                products
            } else {
                adminRepository.searchProductsByTitle(query)
            }
        }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5_000),
            RequestState.Loading
        )
}