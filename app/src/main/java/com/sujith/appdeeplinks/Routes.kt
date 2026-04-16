package com.sujith.appdeeplinks

sealed class Routes(val route: String) {
    object Home : Routes("home")
    object Product : Routes("product/{id}") {
        fun createRoute(id: String): String = "product/$id"
    }
    object Profile : Routes("profile")
    object Offer : Routes("offer")
}
