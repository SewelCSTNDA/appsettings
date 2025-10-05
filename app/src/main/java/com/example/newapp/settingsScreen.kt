package com.example.newapp

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material3.ButtonDefaults.buttonColors
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Settings",
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp
                    )
                },
                colors = topAppBarColors(containerColor = Color.White)
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 24.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.Top),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Account Button
            Button(
                onClick = { navController.navigate("account") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp),
                colors = buttonColors(containerColor = Color(0xFF1565C0)),
                shape = MaterialTheme.shapes.medium
            ) {
                Text("Account", fontSize = 18.sp, color = Color.White)
            }

            // Change Password Button
            Button(
                onClick = { navController.navigate("change_password") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp),
                colors = buttonColors(containerColor = Color(0xFF2E7D32)),
                shape = MaterialTheme.shapes.medium
            ) {
                Text("Change Password", fontSize = 18.sp, color = Color.White)
            }

            // Delete/Deactivate Account Button
            Button(
                onClick = { navController.navigate("delete_deactivate") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp),
                colors = buttonColors(containerColor = Color(0xFFD32F2F)),
                shape = MaterialTheme.shapes.medium
            ) {
                Text("Delete / Deactivate Account", fontSize = 18.sp, color = Color.White)
            }
        }
    }
}
