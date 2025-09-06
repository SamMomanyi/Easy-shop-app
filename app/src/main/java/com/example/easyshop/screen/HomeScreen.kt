package com.example.easyshop.screen

import android.graphics.drawable.Icon
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.navigation.compose.rememberNavController

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.easyshop.pages.CartPage
import com.example.easyshop.pages.FavouritePage
import com.example.easyshop.pages.HomePage
import com.example.easyshop.pages.ProfilePage
import com.google.firebase.Firebase
import com.google.firebase.auth.auth


@Composable
fun HomeScreen(modifier: Modifier = Modifier, navController: NavHostController
) {
    //we use scaffold so we can add the bottom navigation bar

    val navItemList = listOf(
        NavItem("Home",Icons.Default.Home),
        NavItem("Favourite",Icons.Default.Favorite),
        NavItem("Cart",Icons.Default.ShoppingCart),
        NavItem("Profile",Icons.Default.Person)
    )
    //we need to find out which index of the nabitem is selected
    //we use rememberSaveable to remember where we were in navigation when we press the back button
    var selectedIndex by rememberSaveable  {
        mutableStateOf(0)
    }

    Scaffold(
        bottomBar = {
            NavigationBar {
                navItemList.forEachIndexed{index, navItem ->
                NavigationBarItem(
                    selected = index == selectedIndex,
                    onClick = {
                        selectedIndex = index
                    },
                    icon = {
                        Icon(
                            imageVector = navItem.icon,
                            contentDescription = navItem.label,
                        )
                    },
                    label = {
                        Text(text = navItem.label)
                    }
                    )
                }
            }
        }
    ) {
        ContentScreen(modifier = modifier.padding(it), selectedIndex)
    }
}
    @Composable
fun ContentScreen(modifier: Modifier, selectedIndex : Int) {
       //we will check for the selected screen in the homepage using selected index
    when(selectedIndex){
        0-> HomePage(modifier)
        1-> FavouritePage(modifier)
        2-> CartPage(modifier)
        3-> ProfilePage(modifier)
    }
}


data class NavItem(
    val label : String,
    val icon : ImageVector
)



