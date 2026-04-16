package com.sujith.appdeeplinks

import androidx.lifecycle.ViewModel
import androidx.navigation.NavController

class MainViewModel : ViewModel() {
    private var navController: NavController? = null
    
    fun setNavController(controller: NavController) {
        navController = controller
    }
    
    fun navigate(route: String) {
        navController?.navigate(route)
    }
}
