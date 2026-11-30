package eu.phamtung.drumvp

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import eu.phamtung.drumvp.views.ConfigurationView
import eu.phamtung.drumvp.views.DrumView
import eu.phamtung.drumvp.views.MainScreen

@Composable
fun Nav() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "menu") {
        composable("menu"){
            MainScreen(navController)
        }
        composable("drum"){
            DrumView(navController)
        }
        composable("conf"){
            ConfigurationView(navController)
        }
    }
}