package com.testapp.myapplicationerer

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

@Composable
fun NavGraph(
    navController: NavHostController,
    startDestination: String,
    loginViewModel: LoginViewModel,
    modifier: Modifier = Modifier
) {

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(Screen.Login.route) {
            LoginScreen(
                viewModel = loginViewModel,
                onLoginSuccess = {
                    navController.navigate(Screen.Welcome.route) {}
                }
            )
        }

        composable(Screen.Welcome.route) {
            WelcomeScreen()
        }
    }
}

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Welcome : Screen("welcome")
}