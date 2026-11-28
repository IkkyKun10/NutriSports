package org.riezki.nutrisports.data

import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.auth.auth
import dev.gitlive.firebase.firestore.Direction
import dev.gitlive.firebase.firestore.firestore
import dev.gitlive.firebase.storage.File
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.channelFlow
import kotlinx.coroutines.flow.collectLatest
import org.riezki.nutrisports.data.domain.AdminRepository
import org.riezki.nutrisports.shared.domain.Product
import org.riezki.nutrisports.shared.utils.RequestState

/**
 * @author riezky maisyar
 */

class AdminRepositoryImpl : AdminRepository {

    override fun searchProductsByTitle(query: String): Flow<RequestState<List<Product>>> =
        channelFlow {
            try {
                val userId = getCurrentUserId()
                if (userId != null) {
                    val database = Firebase.firestore
                    database.collection(collectionPath = "product")
                        .snapshots
                        .collectLatest { snapshot ->
                            val products = snapshot.documents.map { document ->
                                Product(
                                    id = document.id,
                                    title = document.get(field = "title"),
                                    createAt = document.get(field = "createAt"),
                                    description = document.get(field = "description"),
                                    thumbnail = document.get(field = "thumbnail"),
                                    category = document.get(field = "category"),
                                    flavors = document.get(field = "flavors"),
                                    weight = document.get(field = "weight"),
                                    price = document.get(field = "price"),
                                    isPopular = document.get(field = "isPopular"),
                                    isDiscounted = document.get(field = "isDiscounted"),
                                    isNew = document.get(field = "isNew")
                                )
                            }

                            send(
                                RequestState.Success(
                                    products
                                        .filter { product -> product.title.contains(query, ignoreCase = true) }
                                        .map { it.copy(title = it.title.uppercase()) }
                                )
                            )
                        }
                } else {
                    send(RequestState.Error("Failed to get current user ID"))
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                send(RequestState.Error("Error while searching products by title. ${e.message}"))
            }
        }

    override fun getCurrentUserId(): String? = Firebase.auth.currentUser?.uid

    override fun readLastTenProducts(): Flow<RequestState<List<Product>>> = channelFlow {
        try {
            val userId = getCurrentUserId()
            if (userId != null) {
                val database = Firebase.firestore
                database.collection(collectionPath = "product")
                    .orderBy(field = "createAt", direction = Direction.DESCENDING)
                    .limit(10)
                    .snapshots
                    .collectLatest { snapshot ->
                        val products = snapshot.documents.map { document ->
                            Product(
                                id = document.id,
                                title = document.get(field = "title"),
                                createAt = document.get(field = "createAt"),
                                description = document.get(field = "description"),
                                thumbnail = document.get(field = "thumbnail"),
                                category = document.get(field = "category"),
                                flavors = document.get(field = "flavors"),
                                weight = document.get(field = "weight"),
                                price = document.get(field = "price"),
                                isPopular = document.get(field = "isPopular"),
                                isDiscounted = document.get(field = "isDiscounted"),
                                isNew = document.get(field = "isNew")
                            )
                        }
                        send(RequestState.Success(products))
                    }
            } else {
                send(RequestState.Error("Failed to get current user ID"))
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            send(RequestState.Error("Error while reading last ten products. ${e.message}"))
        }
    }

    override suspend fun createNewProduct(
        product: Product,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        try {
            val userId = getCurrentUserId()
            if (userId != null) {
                val database = Firebase.firestore
                val productCollection = database.collection(collectionPath = "product")
                productCollection.document(product.id).set(product.copy(title = product.title.lowercase()))
                onSuccess()
            } else {
                onError("Failed to get current user ID")
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            println("createNewProduct: Error while creating new product. ${e.message}")
            onError("Error while creating new product. ${e.message}")
        }
    }

    override suspend fun uploadImageToStorage(file: File): String? {
        TODO("Not yet implemented")
    }

    override suspend fun deleteImageFromStorage(
        downloadUrl: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        TODO("Not yet implemented")
    }

    override suspend fun readProductById(id: String): RequestState<Product> {
        TODO("Not yet implemented")
    }

    override suspend fun updateProductThumbnail(
        productId: String,
        downloadUrl: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        TODO("Not yet implemented")
    }

    override suspend fun updateProduct(
        product: Product,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        TODO("Not yet implemented")
    }

    override suspend fun deleteProduct(
        productId: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        TODO("Not yet implemented")
    }
}