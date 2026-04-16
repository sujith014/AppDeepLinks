package com.sujith.appdeeplinks

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navDeepLink
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.sujith.appdeeplinks.ui.screens.HomeScreen
import com.sujith.appdeeplinks.ui.screens.ProductScreen
import com.sujith.appdeeplinks.ui.screens.ProfileScreen
import com.sujith.appdeeplinks.ui.screens.OfferScreen
import com.sujith.appdeeplinks.MainViewModel
import com.sujith.appdeeplinks.Routes

@Composable
fun AppNavigation(intent: android.content.Intent? = null) {
    val navController = rememberNavController()

    // Handle deep link intent
    LaunchedEffect(intent) {
        intent?.data?.let { uri ->
            when {
                uri.path?.startsWith("/home") == true -> {
                    navController.navigate(Routes.Home.route)
                }
                uri.path?.startsWith("/product/") == true -> {
                    val id = uri.lastPathSegment ?: "0"
                    navController.navigate(Routes.Product.createRoute(id))
                }
                uri.path?.startsWith("/profile") == true -> {
                    navController.navigate(Routes.Profile.route)
                }
                uri.path?.startsWith("/offer") == true -> {
                    navController.navigate(Routes.Offer.route)
                }
            }
        }
    }

    NavHost(
        navController = navController,
        startDestination = Routes.Home.route
    ) {
        composable(
            route = Routes.Home.route,
            deepLinks = listOf(navDeepLink { uriPattern = "https://appdeeplinks.com/home" })
        ) {
            HomeScreen(viewModel = viewModel<MainViewModel>(), navController = navController)
        }

        composable(
            route = Routes.Product.route,
            arguments = listOf(navArgument("id") { nullable = false }),
            deepLinks = listOf(navDeepLink { uriPattern = "https://appdeeplinks.com/product/{id}" })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id") ?: "0"
            ProductScreen(id = id)
        }

        composable(
            route = Routes.Profile.route,
            deepLinks = listOf(navDeepLink { uriPattern = "https://appdeeplinks.com/profile" })
        ) {
            ProfileScreen()
        }

        composable(
            route = Routes.Offer.route,
            deepLinks = listOf(navDeepLink { uriPattern = "https://appdeeplinks.com/offer" })
        ) {
            OfferScreen()
        }
    }
}
