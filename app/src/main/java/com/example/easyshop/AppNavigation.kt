package com.example.easyshop

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.material3.Text
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.rememberNavController
import com.example.easyshop.pages.CategoryProductsPage
import com.example.easyshop.pages.ProductDetailsPage
import com.example.easyshop.pages.checkOutPage

import com.example.easyshop.screen.AuthScreen
import com.example.easyshop.screen.HomeScreen
import com.example.easyshop.screen.LoginScreen
import com.example.easyshop.screen.SignupScreen

@Composable
fun AppNavigation(modifier : Modifier = Modifier){

    val navController =  rememberNavController()
    GlobalNavigation.navController = navController //we can then use this everywhere

    NavHost(navController = navController, startDestination = "auth"){
        composable("auth"){
            AuthScreen(modifier,navController)
        }

        composable("login"){
            LoginScreen(modifier,navController)
        }

        composable("signup"){
            SignupScreen(modifier,navController)
        }

        composable("home"){
            HomeScreen(modifier,navController)
        }

        //we have to pass the category id as an argument uniquely to identify the path
        composable("categories-products/{categoryId}"){
            //we then get the id from the arguments
            var categoryId = it.arguments?.getString("categoryId")
            CategoryProductsPage(modifier,categoryId?:"")
        }

        composable("product-details/{productId}"){
            var productId = it.arguments?.getString("productId")
            ProductDetailsPage(modifier,productId?:"")
        }

        composable("checkout"){
            checkOutPage(modifier)
        }
    }
}
//we create a sinlgeton object to access throughout the files
object GlobalNavigation{
    lateinit var navController : NavHostController
}






