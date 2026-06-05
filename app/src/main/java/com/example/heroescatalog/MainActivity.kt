package com.example.heroescatalog

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.heroescatalog.feature_details.presentation.DetailsScreen
import com.example.heroescatalog.feature_details.presentation.DetailsViewModel
import com.example.heroescatalog.feature_list.presentation.ListScreen
import com.example.heroescatalog.feature_list.presentation.ListViewModel
import com.example.heroescatalog.ui.theme.HeroesCatalogTheme
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HeroesCatalogTheme {
                AppNavigation()
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "list") {
        composable("list") {
            val viewModel: ListViewModel = koinViewModel()
            ListScreen(
                viewModel = viewModel,
                onHeroClick = { heroId ->
                    navController.navigate("details/$heroId")
                }
            )
        }
        composable(
            route = "details/{heroId}",
            arguments = listOf(navArgument("heroId") { type = NavType.IntType })
        ) { backStackEntry ->
            val heroId = backStackEntry.arguments?.getInt("heroId") ?: return@composable
            val viewModel: DetailsViewModel = koinViewModel { parametersOf(heroId) }
            DetailsScreen(
                viewModel = viewModel,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}
