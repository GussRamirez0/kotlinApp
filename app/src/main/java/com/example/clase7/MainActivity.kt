package com.example.clase7

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
<<<<<<< HEAD
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.clase7.ui.theme.Clase7Theme
import com.google.firebase.Firebase
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.auth
=======
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.clase7.ui.theme.Clase7Theme
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth   // ← usa la API base (sin KTX)
>>>>>>> 0c90454 (Proyecto Completo)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {

        if (FirebaseApp.getApps(this).isEmpty()){
            FirebaseApp.initializeApp(this)
        }

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
<<<<<<< HEAD

=======
>>>>>>> 0c90454 (Proyecto Completo)
            Clase7Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        MainScreens()
                    }
                }
            }
        }
    }
}

<<<<<<< HEAD
const val SCREEN_LOGIN = "login"
const val SCREEN_REGISTER = "register"
const val SCREEN_HOME = "home"
const val SCREEN_USERS = "users"
const val SCREEN_USERS_FORM = "users_form"

@Composable
fun MainScreens() {

    val context = LocalContext.current

    val navController = rememberNavController()

    var initialScreen: String = SCREEN_LOGIN

    val auth = Firebase.auth
    val currentUser = auth.currentUser

    if (currentUser != null){
=======
const val SCREEN_USER_FORM = "users_form"
const val SCREEN_USERS = "users"
const val SCREEN_HOME = "home"
const val SCREEN_REPORTS_FORM = "reports_form"

@Composable
fun MainScreens() {
    val context = LocalContext.current
    val navController = rememberNavController()

    // Rutas que ya usas por strings.xml para login / register:
    var initialScreen: String = stringResource(R.string.screen_login)

    val auth = FirebaseAuth.getInstance()        // ← sin KTX
    val currentUser = auth.currentUser
    if (currentUser != null) {
>>>>>>> 0c90454 (Proyecto Completo)
        initialScreen = SCREEN_HOME
    }

    NavHost(navController = navController, startDestination = initialScreen) {
<<<<<<< HEAD
        composable(SCREEN_LOGIN) { LoginScreen(navController) }
        composable(SCREEN_REGISTER) { RegisterScreen(navController) }
        composable(SCREEN_HOME) { HomeScreen(navController) }
        composable(SCREEN_USERS) {UserScreen(navController)}
        composable(SCREEN_USERS_FORM) {UsersFormScreen(navController)}
    }
}

=======
        composable(context.getString(R.string.screen_login))    { LoginScreen(navController) }
        composable(context.getString(R.string.screen_register)) { RegisterScreen(navController) }
        composable(SCREEN_HOME)                                 { HomeScreen(navController) }
        composable(SCREEN_USERS)                                { UserScreen(navController) }
        composable(SCREEN_USER_FORM)                            { UsersFormScreen(navController) }
        composable("$SCREEN_USER_FORM/{userId}?",
            arguments = listOf(navArgument("userId"){ type = NavType.StringType })
        ) { backStackEntry ->
            val userId = backStackEntry.arguments?.getString("userId") ?: ""
            UsersFormScreen(navController, userId)
        }
        composable(SCREEN_REPORTS_FORM) {
            ReportsFormScreen(onSaved = { navController.popBackStack() })
        }
    }
}
>>>>>>> 0c90454 (Proyecto Completo)
