package com.firebaseapp.charlieandroidblog.classicapp.presentation_ui.navigation.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.firebaseapp.charlieandroidblog.classicapp.presentation_ui.main_screen.GetMainScreen
import com.firebaseapp.charlieandroidblog.classicapp.presentation_ui.login_screen.LoginScreen
import com.firebaseapp.charlieandroidblog.classicapp.presentation_ui.screen_splash.GetSimpleComposableUI


@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "splash") {
        composable("splash") {
            GetSimpleComposableUI( onNavigate = { //le envias la funcion k hace la navegacion
                    navController.navigate("home")
                }
            )
        }
        composable("home") {
            LoginScreen( goToMainScreen = {
                navController.navigate("mainScreen")
            })
        }

        composable("mainScreen"){
           GetMainScreen()
        }


    }
}