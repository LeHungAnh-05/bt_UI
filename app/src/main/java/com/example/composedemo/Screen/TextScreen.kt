@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.example.composedemo.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.withStyle
import androidx.navigation.NavController
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp

@Composable
fun TextScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "TEXT      ",
                            color = Color(0xFF2196F3) // 🔹 Màu xanh biển cho chữ
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = Color(0xFF2196F3) // 🔹 Màu xanh biển cho icon Back
                        )
                    }
                },
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentAlignment = Alignment.Center
        ) {
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            Text(
                buildAnnotatedString {
                    append("The ")
                    withStyle(style = SpanStyle(textDecoration = TextDecoration.LineThrough)) {
                        append("quick ")
                    }
                    withStyle(style = SpanStyle(color = Color(0xFFB87333), fontWeight = FontWeight.Bold)) {
                        append("Brown\n")
                    }

                    append("fox")
                    withStyle(
                        style = SpanStyle(
                            letterSpacing = 10.sp,
                            fontFamily = FontFamily.Serif
                        )
                    ) {
                        append("jumps ")
                    }
                    withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                        append("over ")
                    }
                    withStyle(
                        style = SpanStyle(
                            fontStyle = FontStyle.Italic,
                            textDecoration = TextDecoration.Underline
                        )
                    ) {
                        append("the ")
                    }
                    withStyle(
                        style = SpanStyle(
                            fontFamily = FontFamily.Cursive,

                            color = Color.Black
                        )
                    ) {
                        append("lazy ")
                    }

                    append("dog.")
                },
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontSize = 46.sp,
                    lineHeight = 42.sp
            )
            )
        }
    }
}}
