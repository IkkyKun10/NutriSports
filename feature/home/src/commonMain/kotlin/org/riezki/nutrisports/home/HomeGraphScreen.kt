package org.riezki.nutrisports.home

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import org.jetbrains.compose.resources.painterResource
import org.riezki.nutrisports.home.component.BottomBar
import org.riezki.nutrisports.home.component.CustomDrawer
import org.riezki.nutrisports.home.domain.BottomBarDestination
import org.riezki.nutrisports.shared.BebasNeueFont
import org.riezki.nutrisports.shared.FontSize
import org.riezki.nutrisports.shared.IconPrimary
import org.riezki.nutrisports.shared.Resources
import org.riezki.nutrisports.shared.Surface
import org.riezki.nutrisports.shared.SurfaceLighter
import org.riezki.nutrisports.shared.TextPrimary
import org.riezki.nutrisports.shared.navigation.Screen

/**
 * @author riezky maisyar
 */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeGraphScreen(
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()
//    var selectedDestination by remember { mutableStateOf(BottomBarDestination.ProductsOverview) }
    val currentRoute = navController.currentBackStackEntryAsState()
    val selectedDestination by remember {
        derivedStateOf {
            val route = currentRoute.value?.destination?.route.toString()
            println("route: $route")
            when {
                route.contains(BottomBarDestination.ProductsOverview.screen.toString()) -> BottomBarDestination.ProductsOverview
                route.contains(BottomBarDestination.Cart.screen.toString()) -> BottomBarDestination.Cart
                route.contains(BottomBarDestination.Categories.screen.toString()) -> BottomBarDestination.Categories
                else -> BottomBarDestination.ProductsOverview
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceLighter)
            .systemBarsPadding()
    ) {
        CustomDrawer(
            onProfileClick = {},
            onContactUsClick = {},
            onSignOutClick = {},
            onAdminPanelClick = {}
        )
//        Scaffold(
//            containerColor = Surface,
//            topBar = {
//                CenterAlignedTopAppBar(
//                    title = {
//                        AnimatedContent(
//                            targetState = selectedDestination
//                        ) { destination ->
//                            Text(
//                                text = destination.title,
//                                fontFamily = BebasNeueFont(),
//                                fontSize = FontSize.LARGE,
//                                color = TextPrimary
//                            )
//                        }
//                    },
//                    navigationIcon = {
//                        IconButton(onClick = {}) {
//                            Icon(
//                                painter = painterResource(Resources.Icon.Menu),
//                                contentDescription = "Menu icon",
//                                tint = IconPrimary
//                            )
//                        }
//                    },
//                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
//                        containerColor = Surface,
//                        titleContentColor = TextPrimary,
//                        scrolledContainerColor = Surface,
//                        navigationIconContentColor = IconPrimary,
//                        actionIconContentColor = IconPrimary
//                    )
//                )
//            }
//        ) { paddingValues ->
//            Column(
//                modifier = Modifier
//                    .fillMaxSize()
//                    .padding(
//                        top = paddingValues.calculateTopPadding(),
//                        bottom = paddingValues.calculateBottomPadding()
//                    )
//            ) {
//                NavHost(
//                    modifier = Modifier.weight(1f),
//                    navController = navController,
//                    startDestination = Screen.ProductsOverview
//                ) {
//                    composable<Screen.ProductsOverview> {
//
//                    }
//                    composable<Screen.Cart> {
//
//                    }
//                    composable<Screen.Categories> {
//
//                    }
//                }
//                Spacer(modifier = Modifier.height(12.dp))
//                Box(
//                    modifier = Modifier
//                        .padding(12.dp)
//                ) {
//                    BottomBar(
//                        modifier = Modifier,
//                        selected = selectedDestination,
//                        onSelected = { destination ->
////                        selectedDestination = destination
//                            navController.navigate(destination.screen) {
//                                launchSingleTop = true
//                                popUpTo<Screen.ProductsOverview> {
//                                    saveState = true
//                                    inclusive = false
//                                }
//                                restoreState = true
//                            }
//                        }
//                    )
//                }
//            }
//        }
    }

}