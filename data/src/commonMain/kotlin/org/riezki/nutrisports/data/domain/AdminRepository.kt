package org.riezki.nutrisports.data.domain

import dev.gitlive.firebase.storage.File
import kotlinx.coroutines.flow.Flow
import org.riezki.nutrisports.shared.domain.Product
import org.riezki.nutrisports.shared.utils.RequestState

/**
 * @author riezky maisyar
 */

interface AdminRepository {
    fun searchProductsByTitle(
        query: String
    ) : Flow<RequestState<List<Product>>>

    fun getCurrentUserId() : String?

    fun readLastTenProducts() : Flow<RequestState<List<Product>>>

    suspend fun createNewProduct(
        product: Product,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    )

    suspend fun uploadImageToStorage(file: File) : String?
    suspend fun deleteImageFromStorage(
        downloadUrl: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    )

    suspend fun readProductById(id: String): RequestState<Product>
    suspend fun updateProductThumbnail(
        productId: String,
        downloadUrl: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit,
    )

    suspend fun updateProduct(
        product: Product,
        onSuccess: () -> Unit,
        onError: (String) -> Unit,
    )

    suspend fun deleteProduct(
        productId: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit,
    )
}