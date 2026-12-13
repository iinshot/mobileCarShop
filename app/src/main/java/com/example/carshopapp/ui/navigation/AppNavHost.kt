package com.example.carshopapp.ui.navigation

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.carshopapp.R
import com.example.carshopapp.ui.screens.auth.ConfirmEmailScreen
import com.example.carshopapp.ui.screens.auth.LoginScreen
import com.example.carshopapp.ui.screens.auth.RegisterScreen
import com.example.carshopapp.ui.screens.cars.CarFormScreen
import com.example.carshopapp.ui.screens.cars.CarsScreen
import com.example.carshopapp.ui.screens.catalog.EntityFormScreen
import com.example.carshopapp.ui.screens.catalog.EntityListScreen
import com.example.carshopapp.ui.screens.favorites.FavoritesScreen
import com.example.carshopapp.ui.screens.home.HomeScreen
import com.example.carshopapp.ui.screens.workers.WorkersScreen
import com.example.carshopapp.util.ServiceLocator
import kotlinx.coroutines.launch

@Composable
fun AppNavHost(
    startDestination: String,
    onLanguageChange: (String) -> Unit
) {
    val navController = rememberNavController()
    val scope = rememberCoroutineScope()
    var showAbout by remember { mutableStateOf(false) }

    if (showAbout) {
        AlertDialog(
            onDismissRequest = { showAbout = false },
            confirmButton = {
                TextButton(onClick = { showAbout = false }) { Text(stringResource(R.string.back)) }
            },
            title = { Text(stringResource(R.string.menu_about)) },
            text = { Text(stringResource(R.string.about_text)) }
        )
    }

    val goHome: () -> Unit = {
        navController.navigate(Routes.HOME) {
            popUpTo(0) { inclusive = true }
        }
    }
    val goLogin: () -> Unit = {
        navController.navigate(Routes.LOGIN) {
            popUpTo(0) { inclusive = true }
        }
    }
    val logout: () -> Unit = {
        scope.launch {
            ServiceLocator.authRepository.logout()
            goLogin()
        }
    }

    NavHost(navController = navController, startDestination = startDestination) {

        composable(Routes.LOGIN) {
            LoginScreen(
                onLoggedIn = goHome,
                onNavigateRegister = { navController.navigate(Routes.REGISTER) }
            )
        }

        composable(Routes.REGISTER) {
            RegisterScreen(
                onRegistered = { email, verified ->
                    if (verified) {
                        // Подтверждение почты отключено на сервере — сразу на вход
                        navController.navigate(Routes.LOGIN) {
                            popUpTo(Routes.LOGIN) { inclusive = true }
                        }
                    } else {
                        navController.navigate(Routes.confirm(email))
                    }
                },
                onNavigateLogin = { navController.popBackStack() }
            )
        }

        composable(
            Routes.CONFIRM,
            arguments = listOf(navArgument("email") { type = NavType.StringType })
        ) { entry ->
            val email = entry.arguments?.getString("email") ?: ""
            ConfirmEmailScreen(
                email = email,
                onConfirmed = goLogin
            )
        }

        composable(Routes.HOME) {
            HomeScreen(
                onOpenCars = { navController.navigate(Routes.CARS) },
                onOpenWorkers = { navController.navigate(Routes.WORKERS) },
                onOpenCatalog = { section -> navController.navigate(Routes.catalog(section)) },
                onOpenFavorites = { navController.navigate(Routes.FAVORITES) },
                onLanguage = onLanguageChange,
                onAbout = { showAbout = true },
                onLogout = logout
            )
        }

        composable(Routes.CARS) {
            CarsScreen(
                onBack = { navController.popBackStack() },
                onAddCar = { navController.navigate(Routes.carForm()) },
                onEditCar = { vin -> navController.navigate(Routes.carForm(vin)) }
            )
        }

        composable(
            Routes.CAR_FORM,
            arguments = listOf(navArgument("vin") {
                type = NavType.StringType
                nullable = true
                defaultValue = null
            })
        ) { entry ->
            val vin = entry.arguments?.getString("vin")
            CarFormScreen(
                vin = vin,
                onBack = { navController.popBackStack() },
                onSaved = { navController.popBackStack() }
            )
        }

        composable(Routes.WORKERS) {
            WorkersScreen(onBack = { navController.popBackStack() })
        }

        composable(
            Routes.CATALOG,
            arguments = listOf(
                navArgument("section") { type = NavType.StringType }
            )
        ) { entry ->
            val section = entry.arguments?.getString("section") ?: ""
            EntityListScreen(
                section = section,
                onBack = { navController.popBackStack() },
                onAdd = { s -> navController.navigate(Routes.entityForm(s)) },
                onEdit = { s, id -> navController.navigate(Routes.entityForm(s, id)) }
            )
        }

        composable(
            Routes.ENTITY_FORM,
            arguments = listOf(
                navArgument("section") { type = NavType.StringType },
                navArgument("id") {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                }
            )
        ) { entry ->
            val section = entry.arguments?.getString("section") ?: ""
            val id = entry.arguments?.getString("id")
            EntityFormScreen(
                section = section,
                id = id,
                onBack = { navController.popBackStack() },
                onSaved = { navController.popBackStack() }
            )
        }

        composable(Routes.FAVORITES) {
            FavoritesScreen(onBack = { navController.popBackStack() })
        }
    }
}
