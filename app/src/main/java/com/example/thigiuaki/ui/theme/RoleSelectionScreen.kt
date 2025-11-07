package com.example.thigiuaki

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun RoleSelectionScreen(
    onAdminSelected: () -> Unit,
    onCustomerSelected: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Chọn Vai trò",
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(Modifier.height(30.dp))

        Button(
            onClick = onAdminSelected,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text("Quản trị viên (Admin)")
        }

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = onCustomerSelected,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text("Khách hàng")
        }
    }
}