package com.example.newapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.newapp.ui.theme.NewAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NewAppTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    SettingsNavGraph()
                }
            }
        }
    }
}

@Composable
fun SettingsNavGraph() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "settings_main") {

        composable("settings_main") {
            SettingsScreen(navController)
        }

        composable("account") {
            AccountScreen(navController)
        }

        composable("account_info") {
            AccountInformationScreen(navController)
        }

        composable("change_password") {
            ChangePasswordScreen(navController)
        }

        composable("delete_deactivate") {
            DeleteDeactivateScreen(navController)
        }
    }
}

/*sigma*/
/*sigma*/