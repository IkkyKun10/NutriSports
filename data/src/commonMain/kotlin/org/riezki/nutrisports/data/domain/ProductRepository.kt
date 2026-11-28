package org.riezki.nutrisports.data.domain

import kotlinx.coroutines.flow.Flow
import org.riezki.nutrisports.shared.domain.Product
import org.riezki.nutrisports.shared.domain.ProductCategory
import org.riezki.nutrisports.shared.utils.RequestState

/**
 * @author riezky maisyar
 */

interface ProductRepository {
    fun getCurrentUserId() : String?
    fun readDiscountedProducts() : Flow<RequestState<List<Product>>>
    fun readNewProducts() : Flow<RequestState<List<Product>>>
    fun readProductByIdFlow(id: String) : Flow<RequestState<Product>>
    fun readProductByIdsFlow(ids: List<String>) : Flow<RequestState<List<Product>>>
    fun readProductByCategoryFlow(category: ProductCategory) : Flow<RequestState<List<Product>>>
}