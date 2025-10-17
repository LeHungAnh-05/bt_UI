package com.example.composedemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.example.composedemo.screens.*


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ComposeDemoApp()
        }
    }
}

@Composable
fun ComposeDemoApp() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "home") {
        composable("home") { HomeScreen(navController) }
        composable("text") { TextScreen(navController) }
        composable("image") { ImageScreen(navController) }
        composable("passwordfield") { PasswordFieldScreen(navController) }
        composable("textfield") { TextFieldScreen(navController) }
        composable("column") { ColumnScreen(navController) }
        composable("row") { RowScreen(navController) }
    }
}
