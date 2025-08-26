package com.example.clipkart

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.clipkart.pages.CategoryProductPage
import com.example.clipkart.pages.ProductDetailsPage
import com.example.clipkart.screens.AuthScreen
import com.example.clipkart.screens.HomeScreen
import com.example.clipkart.screens.Login
import com.example.clipkart.screens.SignUp
import com.google.firebase.Firebase
import com.google.firebase.auth.auth

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    GlobalNavigation.navController = navController
    val isLoggedIn = Firebase.auth.currentUser != null
    val firstPage = if (isLoggedIn) "home" else "auth"
    NavHost(navController = navController, firstPage) {
        composable("auth") {
            // This is the entry point of the app, where we show the authentication screen.
            AuthScreen(modifier,navController)
        }
        composable("login"){
            // This is where the login screen will be displayed.
            Login(modifier = modifier, navController)
        }
        composable("signup") {
            // This is where the sign-up screen will be displayed.
            SignUp(modifier = modifier, navController)
        }
        composable("home") {
            // This is where the sign-up screen will be displayed.
            HomeScreen(modifier = modifier, navController)
        }
        composable("category-product/{categoryId}") {
            val categoryId = it.arguments?.getString("categoryId")
            CategoryProductPage(modifier, categoryId = categoryId)
        }
        composable("product-details/{productId}") {
            val productID = it.arguments?.getString("productId")
            ProductDetailsPage(modifier, productId = productID)
        }
    }
}
object GlobalNavigation {
    lateinit var navController: NavHostController
}