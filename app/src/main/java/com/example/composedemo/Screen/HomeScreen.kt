@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.example.composedemo.screens

import androidx.compose.foundation.layout.*
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun HomeScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "UI Components List",
                            color = Color(0xFF2196F3) // 🔹 Màu xanh biển cho chữ
                        )
                    }
                },
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(horizontal = 20.dp, vertical = 16.dp)
                .fillMaxSize(),

            verticalArrangement = Arrangement.spacedBy(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CategorySection(
                title = "Display",
                buttons = listOf("Text" to "text", "Image" to "image"),
                navController = navController
            )

            CategorySection(
                title = "Input",
                buttons = listOf("TextField" to "textfield", "PasswordField" to "passwordfield"),
                navController = navController
            )
            CategorySection(
                title = "Layout",
                buttons = listOf("Column" to "column", "Row" to "row"),
                navController = navController
            )
        }
    }
}

@Composable
fun CategorySection(
    title: String,
    buttons: List<Pair<String, String>>,
    navController: NavController
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(text = title, style = MaterialTheme.typography.headlineSmall)
        buttons.forEach { (label, route) ->
            Button(
                onClick = { navController.navigate(route) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                        colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF366BA4), // Màu xanh biển
                        contentColor = Color.White
                        )
            ) {
                Text(label)
            }
        }
    }
}
