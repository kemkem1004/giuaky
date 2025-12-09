package com.example.thigiuaki.ui.screens // ✅ PACKAGE CON CỦA PROFILESCREEN

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
// ✅ IMPORT TẤT CẢ CÁC ICON CẦN THIẾT (bao gồm ChevronRight, Favorite, ExitToApp)
import androidx.compose.material.icons.filled.* import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// --- Reusable Component: Profile Item ---
@Composable
fun ProfileSettingItem(
    iconVector: ImageVector,
    title: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 12.dp, horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        // Bên trái: Icon và Text
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = iconVector,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(Modifier.width(16.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge
            )
        }

        // Bên phải: Biểu tượng ChevronRight
        Icon(
            imageVector = Icons.Default.ChevronRight,
            contentDescription = null
        )
    }
}

// --- Main Screen Composable ---
@Composable
fun ProfileScreen(
    onLogout: () -> Unit,
    onNavigateToWishlist: () -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "Hồ sơ cá nhân",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(16.dp)
        )
        Divider(Modifier.padding(horizontal = 16.dp))

        // Mục 1: Danh sách yêu thích
        ProfileSettingItem(
            iconVector = Icons.Default.Favorite,
            title = "Danh sách yêu thích",
            onClick = onNavigateToWishlist
        )
        Divider(Modifier.padding(horizontal = 16.dp))

        // Mục 2: Đăng xuất
        ProfileSettingItem(
            iconVector = Icons.Default.ExitToApp,
            title = "Đăng xuất",
            onClick = onLogout
        )
    }
}

// --- Preview ---
@Preview(showBackground = true)
@Composable
fun PreviewProfileScreen() {
    MaterialTheme {
        ProfileScreen(
            onLogout = {},
            onNavigateToWishlist = {}
        )
    }
}