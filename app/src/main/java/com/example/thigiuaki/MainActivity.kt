package com.example.thigiuaki

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.core.view.WindowCompat
import com.example.thigiuaki.ui.theme.ThigiuakiTheme
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // FIX LỖI UI XML
        WindowCompat.setDecorFitsSystemWindows(window, false)

        // Khởi tạo Firebase
        FirebaseApp.initializeApp(this)

        setContent {
            ThigiuakiApp()
        }
    }
}

// Định nghĩa các trạng thái/màn hình điều hướng
sealed class Screen {
    object RoleSelection : Screen()
    object AdminLogin : Screen()
    object AdminManager : Screen()
    object ProductList : Screen()
}

@Composable
fun ThigiuakiApp() {
    val auth = FirebaseAuth.getInstance()

    ThigiuakiTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            var currentScreen by remember { mutableStateOf<Screen>(Screen.RoleSelection) }

            // Hàm xử lý đăng xuất chung
            val handleLogout: () -> Unit = {
                auth.signOut()
                currentScreen = Screen.RoleSelection
            }

            when (currentScreen) {

                is Screen.RoleSelection -> RoleSelectionScreen(
                    onAdminSelected = { currentScreen = Screen.AdminLogin },
                    onCustomerSelected = { currentScreen = Screen.ProductList }
                )

                is Screen.AdminLogin -> LoginScreen(
                    onLoginSuccess = { role ->
                        if (role == "admin") {
                            currentScreen = Screen.AdminManager // Chuyển đến AdminScreen
                        } else {
                            currentScreen = Screen.ProductList // Chuyển đến Khách hàng nếu role khác "admin"
                        }
                    },
                    onBack = { currentScreen = Screen.RoleSelection }
                )

                is Screen.AdminManager -> AdminScreen(
                    onLogout = handleLogout
                )

                is Screen.ProductList -> ProductListScreen(
                    onLogout = handleLogout
                )
            }
        }
    }
}