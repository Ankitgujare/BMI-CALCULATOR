package com.example.bmicalculator.Navigation

import androidx.compose.runtime.Composable

import com.example.bmicalculator.GenderScreen
import com.example.bmicalculator.InputScreen
import com.example.bmicalculator.ui.theme.ResultScreen
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Gender.route
    ) {

        composable(Screen.Gender.route) {
            GenderScreen(
                onContinue = {
                    navController.navigate(Screen.Input.route)
                }
            )
        }

        composable(Screen.Input.route) {
            InputScreen(
                onCalculate = {
                    navController.navigate(Screen.Result.route)
                }
            )
        }

        composable(Screen.Result.route) {
            ResultScreen(
                onClose = {
                    navController.popBackStack(
                        Screen.Gender.route,
                        inclusive = false
                    )
                }
            )
        }
    }
}
