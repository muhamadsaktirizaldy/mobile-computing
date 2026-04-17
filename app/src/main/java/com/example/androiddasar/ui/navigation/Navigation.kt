package com.example.androiddasar.ui.navigation

import android.R.attr.type
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.navArgument
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.androiddasar.ui.screens.UserDetailScreen
import com.example.androiddasar.ui.screens.UserListScreen
import com.example.androiddasar.ui.state.UserUiState
import com.example.androiddasar.viewmodel.UserViewModel

@Composable
fun Navigation(
    navController: NavHostController,
    viewModel: UserViewModel = viewModel(), // buat instance viewModel di sini
) {
    NavHost(
        navController = navController,
        startDestination = "user_list"
    ) {
        // Route Daftar User
        composable("user_list") {
            val uiState by viewModel.uiState.collectAsState()

            UserListScreen(
                uiState = uiState,
                onUserClicked = { userId ->
                    navController.navigate("user_detail/$userId")
                },
                onRetryClick = {
                    viewModel.fetchUsers()
                }
            )
        }

        // Detail Screen
        composable(
            route = "user_detail/{userId}",
            arguments = listOf(
                navArgument("userId") { type = NavType.IntType }
            )
        ) { backStackEntry ->

            val userId = backStackEntry.arguments?.getInt("userId")

            val user = when (val state = viewModel.uiState.collectAsState().value) {
                is UserUiState.Success -> {
                    state.users.find { it.id == userId }
                }
                else -> null
            }

            if (user != null) {
                UserDetailScreen(user = user)
            } else {
                Text("User tidak ditemukan")
            }
        }
    }
}