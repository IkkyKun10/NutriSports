package org.riezki.nutrisports.manage_product

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import org.riezki.nutrisports.data.domain.AdminRepository
import org.riezki.nutrisports.shared.domain.ProductCategory
import org.riezki.nutrisports.shared.utils.RequestState
import kotlin.time.Clock
import kotlin.time.ExperimentalTime
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

/**
 * @author riezky maisyar
 */

@OptIn(ExperimentalUuidApi::class, ExperimentalTime::class)
data class ManageProductState(
    val id: String = Uuid.random().toHexString(),
    val createAt: Long = Clock.System.now().toEpochMilliseconds(),
    val title: String = "",
    val description: String = "",
    val thumbnail: String = "thumnail",
    val category: ProductCategory = ProductCategory.Protein,
    val flavor: String = "",
    val weight: Int? = null,
    val price: Double = 0.0,
    val isNew: Boolean = false,
    val isPopular: Boolean = false,
    val isDiscounted: Boolean = false
) {
    fun isFormValid() : Boolean {
        return title.isNotEmpty() &&
                description.isNotEmpty() &&
                thumbnail.isNotEmpty() &&
                price != 0.0
    }
}

class ManageProductViewModel(
    private val saveStateHandle: SavedStateHandle,
    private val adminRepository: AdminRepository
) : ViewModel() {
    private val productId = saveStateHandle.get<String>("id") ?: ""

    private val _state = MutableStateFlow(ManageProductState())
    private val state = _state.asStateFlow()

    var thumbnailUploaderState: RequestState<Unit> by mutableStateOf(RequestState.Idle)
        private set

    fun onUpdateId(value: String) {
        _state.update { it.copy(id = value) }
    }

    fun onUpdateTitle(value: String) {
        _state.update { it.copy(title = value) }
    }

    fun onUpdateCreateAt(value: Long) {
        _state.update { it.copy(createAt = value) }
    }

    fun onUpdateDescription(value: String) {
        _state.update { it.copy(description = value) }
    }

    fun onUpdateThumbnail(value: String) {
        _state.update { it.copy(thumbnail = value) }
    }

    fun onUpdateCategory(value: ProductCategory) {
        _state.update { it.copy(category = value) }
    }

    fun onUpdateFlavor(value: String) {
        _state.update { it.copy(flavor = value) }
    }

    fun onUpdateWeight(value: Int?) {
        _state.update { it.copy(weight = value) }
    }

    fun onUpdatePrice(value: Double) {
        _state.update { it.copy(price = value) }
    }

    fun onUpdateNew(value: Boolean) {
        _state.update { it.copy(isNew = value) }
    }

    fun onUpdatePopular(value: Boolean) {
        _state.update { it.copy(isPopular = value) }
    }

    fun onUpdateDiscounted(value: Boolean) {
        _state.update { it.copy(isDiscounted = value) }
    }

    fun onUpdateThumbnailUploaderState(value: RequestState<Unit>) {
        thumbnailUploaderState = value
    }

    fun onCreateNewProduct(
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        
    }
}