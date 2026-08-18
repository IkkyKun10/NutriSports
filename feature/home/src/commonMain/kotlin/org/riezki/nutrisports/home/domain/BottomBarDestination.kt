package org.riezki.nutrisports.home.domain

import org.jetbrains.compose.resources.DrawableResource
import org.riezki.nutrisports.shared.Resources
import org.riezki.nutrisports.shared.navigation.Screen

/**
 * @author riezky maisyar
 */

enum class BottomBarDestination(
    val icon: DrawableResource,
    val title: String,
    val screen: Screen
) {
    ProductsOverview(
        icon = Resources.Icon.Home,
        title = "Nutri Sport",
        screen = Screen.ProductsOverview
    ),
    Cart(
        icon = Resources.Icon.ShoppingCart,
        title = "Cart",
        screen = Screen.Cart
    ),
    Categories(
        icon = Resources.Icon.Categories,
        title = "Categories",
        screen = Screen.Categories
    ),
}