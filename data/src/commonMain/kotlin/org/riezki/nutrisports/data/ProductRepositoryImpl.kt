package org.riezki.nutrisports.data

import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.auth.auth
import dev.gitlive.firebase.firestore.firestore
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.channelFlow
import kotlinx.coroutines.flow.collectLatest
import org.riezki.nutrisports.data.domain.ProductRepository
import org.riezki.nutrisports.shared.domain.Product
import org.riezki.nutrisports.shared.domain.ProductCategory
import org.riezki.nutrisports.shared.utils.RequestState

/**
 * @author riezky maisyar
 */

class ProductRepositoryImpl : ProductRepository {

    override fun getCurrentUserId(): String? = Firebase.auth.currentUser?.uid

    override fun readDiscountedProducts(): Flow<RequestState<List<Product>>> = channelFlow {
        try {
            val userId = getCurrentUserId()
            if (userId != null) {
                val database = Firebase.firestore
                database.collection(collectionPath = "product")
                    .where { "isDiscounted" equalTo true }
                    .snapshots
                    .collectLatest { query ->
                        val products = query.documents.map { document ->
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
                send(RequestState.Error("User is not authenticated"))
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            send(RequestState.Error(e.message ?: "An error occurred"))
        }
    }

    override fun readNewProducts(): Flow<RequestState<List<Product>>> = channelFlow {
        try {
            val userId = getCurrentUserId()
            if (userId != null) {
                val database = Firebase.firestore
                database.collection(collectionPath = "product")
                    .where { "isNew" equalTo true }
                    .snapshots
                    .collectLatest { query ->
                        val products = query.documents.map { document ->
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
                send(RequestState.Error("User is not authenticated"))
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            send(RequestState.Error(e.message ?: "An error occurred"))
        }
    }

    override fun readProductByIdFlow(id: String): Flow<RequestState<Product>> = channelFlow {
        try {
            val userId = getCurrentUserId()
            if (userId != null) {
                val database = Firebase.firestore
                database.collection(collectionPath = "product")
                    .document(id)
                    .snapshots
                    .collectLatest { document ->
                        if (document.exists) {
                            val product = Product(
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
                            send(RequestState.Success(product))
                        } else {
                            send(RequestState.Error("Product document does not exist"))
                        }
                    }
            } else {
                send(RequestState.Error("User is not authenticated"))
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            send(RequestState.Error(e.message ?: "An error occurred"))
        }
    }

    override fun readProductByIdsFlow(ids: List<String>): Flow<RequestState<List<Product>>> =
        channelFlow {
            try {
                val userId = getCurrentUserId()
                if (userId != null) {
                    val database = Firebase.firestore
                    val producCollection = database.collection(collectionPath = "product")
                    val allProducts = mutableListOf<Product>()
                    val chunk = ids.chunked(10)

                    chunk.forEachIndexed { index, chunk ->
                        producCollection
                            .where { "id" inArray chunk }
                            .snapshots
                            .collectLatest { query ->
                                val products = query.documents.map {
                                    Product(
                                        id = it.id,
                                        title = it.get(field = "title"),
                                        createAt = it.get(field = "createAt"),
                                        description = it.get(field = "description"),
                                        thumbnail = it.get(field = "thumbnail"),
                                        category = it.get(field = "category"),
                                        flavors = it.get(field = "flavors"),
                                        weight = it.get(field = "weight"),
                                        price = it.get(field = "price"),
                                        isPopular = it.get(field = "isPopular"),
                                        isDiscounted = it.get(field = "isDiscounted"),
                                        isNew = it.get(field = "isNew")
                                    )
                                }
                                allProducts.addAll(products.map { it.copy(title = it.title.uppercase()) })
                                if (index == chunk.lastIndex) {
                                    send(RequestState.Success(allProducts))
                                }
                            }
                    }
                } else {
                    send(RequestState.Error("User is not authenticated"))
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                send(RequestState.Error(e.message ?: "An error occurred"))
            }
        }

    override fun readProductByCategoryFlow(category: ProductCategory): Flow<RequestState<List<Product>>> =
        channelFlow {
            try {
                val userId = getCurrentUserId()
                if (userId != null) {
                    val database = Firebase.firestore
                    database.collection(collectionPath = "product")
                        .where { "category" equalTo category.name }
                        .snapshots
                        .collectLatest { query ->
                            val products = query.documents.map { document ->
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
                    send(RequestState.Error("User is not authenticated"))
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                send(RequestState.Error(e.message ?: "An error occurred"))
            }
        }
}