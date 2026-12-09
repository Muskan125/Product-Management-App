package com.practice.trialapp.presentation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.practice.trialapp.presentation.navigation.NavItem
import com.practice.trialapp.presentation.product.ProductListScreen

@Composable
fun MainScreen(modifier: Modifier = Modifier) {

    val navItemlist = listOf(
        NavItem("Home", icon = Icons.Default.Home),
        NavItem("Notification", icon = Icons.Default.Notifications),
        NavItem("Profile", icon = Icons.Default.Person),
        NavItem("Setting", icon = Icons.Default.Settings),
    )
    var selected by remember { mutableIntStateOf(0) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar {
                navItemlist.forEachIndexed { index, item ->
                    NavigationBarItem(
                        selected = selected == index,
                        onClick = {
                            selected = index
                        },
                        icon = {
                            Icon(imageVector = item.icon, contentDescription = "icon")
                        },
                        label = { Text(text = item.label) })
                }
            }
        }) { innerPadding ->
        ContentScreen(Modifier.padding(innerPadding), selected)
    }
}

@Composable
fun ContentScreen(modifier: Modifier = Modifier, selectedIndex : Int) {
    when(selectedIndex) {
        0 -> ProductListScreen()
        1 ->Screen2{}
        2 ->Screen3{}
        3 ->Screen4{}
    }
}