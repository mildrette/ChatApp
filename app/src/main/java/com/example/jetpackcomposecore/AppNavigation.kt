package com.example.jetpackcomposecore

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.jetpackcomposecore.screen.AuthScreen
import com.example.jetpackcomposecore.screen.Login
import com.example.jetpackcomposecore.screen.Signup

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
 val navController = rememberNavController()

 NavHost(navController = navController, startDestination = "landing") {
  composable("landing") {
   Landing(navController, modifier)
  }
  composable("home") {
   Home(navController)
  }
  composable("login") {
   Login(navController)
  }
  composable("signup") {
   Signup(navController)
  }
  composable("auth") {
   AuthScreen()
  }
 }
}
