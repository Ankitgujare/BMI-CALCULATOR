package com.example.bmicalculator.Navigation

sealed class Screen(val route: String) {
    object Gender : Screen("gender")
    object Input : Screen("input")
    object Result : Screen("result")
}