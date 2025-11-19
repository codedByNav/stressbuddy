package com.stressbuddy.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.stressbuddy.app.ui.screens.ArchiveScreen
import com.stressbuddy.app.ui.screens.LoginScreen
import com.stressbuddy.app.ui.screens.PrivacyScreen
import com.stressbuddy.app.ui.screens.ReferralScreen
import com.stressbuddy.app.ui.screens.SessionScreen
import com.stressbuddy.app.ui.screens.SettingsScreen
import com.stressbuddy.app.ui.screens.WalletScreen
import com.stressbuddy.app.ui.theme.StressBuddyTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            StressBuddyTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    StressBuddyAppRoot()
                }
            }
        }
    }
}

@Composable
fun StressBuddyAppRoot() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(onLoggedIn = { navController.navigate("session") { popUpTo("login") { inclusive = true } } })
        }
        composable("session") {
            SessionScreen(
                onOpenWallet = { navController.navigate("wallet") },
                onOpenArchive = { navController.navigate("archive") },
                onOpenSettings = { navController.navigate("settings") }
            )
        }
        composable("wallet") {
            WalletScreen(
                onBack = { navController.popBackStack() },
                onOpenReferral = { navController.navigate("referral") }
            )
        }
        composable("referral") { ReferralScreen(onBack = { navController.popBackStack() }) }
        composable("archive") { ArchiveScreen(onBack = { navController.popBackStack() }) }
        composable("settings") { SettingsScreen(onBack = { navController.popBackStack() }, onOpenPrivacy = { navController.navigate("privacy") }) }
        composable("privacy") { PrivacyScreen(onBack = { navController.popBackStack() }) }
    }
}


