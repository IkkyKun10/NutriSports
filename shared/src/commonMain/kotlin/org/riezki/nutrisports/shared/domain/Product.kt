package org.riezki.nutrisports.shared.domain

import androidx.compose.runtime.Stable
import androidx.compose.ui.graphics.Color
import kotlinx.serialization.Serializable
import org.riezki.nutrisports.shared.CategoryBlue
import org.riezki.nutrisports.shared.CategoryGreen
import org.riezki.nutrisports.shared.CategoryPurple
import org.riezki.nutrisports.shared.CategoryRed
import org.riezki.nutrisports.shared.CategoryYellow
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

/**
 * @author riezky maisyar
 */

@OptIn(ExperimentalTime::class)
@Serializable
@Stable
data class Product(
    val id: String,
    val createAt: Long = Clock.System.now().toEpochMilliseconds(),
    val title: String,
    val description: String,
    val thumbnail: String,
    val category: String,
    val flavors: List<String>? = null,
    val weight: Int? = null,
    val price: Double,
    val isPopular: Boolean = false,
    val isDiscounted: Boolean = false,
    val isNew: Boolean = false
)

enum class ProductCategory(
    val title: String,
    val color: Color
) {
    Protein(
        title = "Protein",
        color = CategoryYellow
    ),
    Creatine(
        title = "Creatin",
        color = CategoryBlue
    ),
    PreWorkout(
        title = "Pre-Workout",
        color = CategoryGreen
    ),
    Gainers(
        title = "Gainers",
        color = CategoryPurple
    ),
    Accessories(
        title = "Accessories",
        color = CategoryRed
    )
}