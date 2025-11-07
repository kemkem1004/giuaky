package com.example.thigiuaki

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.example.thigiuaki.model.Product
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ktx.toObject

@Composable
fun AdminScreen(
    onLogout: () -> Unit
) {
    val db = FirebaseFirestore.getInstance()

    // Trạng thái nhập liệu
    var newName by remember { mutableStateOf("") }
    var newPrice by remember { mutableStateOf("") }
    var newType by remember { mutableStateOf("") }
    var newImageUrl by remember { mutableStateOf("") }
    var selectedImageLabel by remember { mutableStateOf("Ảnh mặc định 1") }
    var products by remember { mutableStateOf(listOf<Product>()) }
    var expanded by remember { mutableStateOf(false) }

    // Trạng thái chỉnh sửa
    var editingProduct by remember { mutableStateOf<Product?>(null) }

    // Danh sách ảnh mẫu có sẵn
    val imageOptions = listOf(
        "Ảnh mặc định 1" to "https://img.icons8.com/ios-filled/200/camera.png",
        "Ảnh mặc định 2" to "https://img.icons8.com/ios-filled/200/gallery.png",
        "Ảnh mặc định 3" to "https://img.icons8.com/ios-filled/200/compass.png"
    )
    var selectedImageUrl by remember { mutableStateOf(imageOptions.first().second) }

    // Lắng nghe Firestore
    LaunchedEffect(Unit) {
        db.collection("products").addSnapshotListener { snapshot, _ ->
            val list = snapshot?.documents?.mapNotNull { doc ->
                val p = doc.toObject<Product>()
                p?.copy(id = doc.id)
            } ?: emptyList()
            products = list
        }
    }

    Scaffold(
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Trang quản trị (Admin)", style = MaterialTheme.typography.headlineSmall)
                Button(onClick = onLogout) { Text("Đăng xuất") }
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {

            // ----- Tiêu đề -----
            Text(
                if (editingProduct != null) "✏️ Chỉnh sửa sản phẩm:" else "➕ Thêm sản phẩm mới:",
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(Modifier.height(8.dp))

            // ----- Nhập dữ liệu -----
            OutlinedTextField(
                value = newName,
                onValueChange = { newName = it },
                label = { Text("Tên sản phẩm") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = newPrice,
                onValueChange = { newPrice = it },
                label = { Text("Giá") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))

            // Dropdown chọn ảnh mẫu
            Box(modifier = Modifier.fillMaxWidth()) {
                OutlinedTextField(
                    value = selectedImageLabel,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Chọn ảnh mặc định") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { expanded = true }
                )
                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    imageOptions.forEach { (label, url) ->
                        DropdownMenuItem(
                            text = { Text(label) },
                            onClick = {
                                selectedImageLabel = label
                                selectedImageUrl = url
                                expanded = false
                            }
                        )
                    }
                }
            }

            Spacer(Modifier.height(8.dp))

            // Nhập URL ảnh Internet
            OutlinedTextField(
                value = newImageUrl,
                onValueChange = { newImageUrl = it },
                label = { Text("Hoặc nhập URL ảnh Internet (tùy chọn)") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(8.dp))

            val previewImageUrl = if (newImageUrl.isNotBlank()) newImageUrl else selectedImageUrl
            Image(
                painter = rememberAsyncImagePainter(previewImageUrl),
                contentDescription = "Ảnh xem trước",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
            )

            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = newType,
                onValueChange = { newType = it },
                label = { Text("Loại sản phẩm") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(16.dp))

            // ----- Nút thêm / cập nhật -----
            Button(
                onClick = {
                    val priceValue = newPrice.toDoubleOrNull() ?: 0.0
                    if (newName.isBlank() || priceValue <= 0) return@Button

                    val imageUrlToSave =
                        if (newImageUrl.isNotBlank()) newImageUrl else selectedImageUrl

                    val productToSave = Product(
                        id = editingProduct?.id ?: "",
                        name = newName.trim(),
                        price = priceValue,
                        type = newType.trim(),
                        imageUrl = imageUrlToSave
                    )

                    if (editingProduct != null) {
                        // 🔁 Cập nhật sản phẩm
                        db.collection("products")
                            .document(editingProduct!!.id)
                            .set(productToSave)
                            .addOnSuccessListener {
                                Log.d("Firestore", "✅ Cập nhật sản phẩm: ${editingProduct!!.id}")
                                editingProduct = null
                                newName = ""
                                newPrice = ""
                                newType = ""
                                newImageUrl = ""
                                selectedImageLabel = "Ảnh mặc định 1"
                            }
                            .addOnFailureListener { e ->
                                Log.e("Firestore", "❌ Lỗi cập nhật: ${e.message}")
                            }
                    } else {
                        // ➕ Thêm mới sản phẩm
                        db.collection("products")
                            .add(productToSave)
                            .addOnSuccessListener {
                                Log.d("Firestore", "✅ Đã thêm sản phẩm: ${it.id}")
                                newName = ""
                                newPrice = ""
                                newType = ""
                                newImageUrl = ""
                                selectedImageLabel = "Ảnh mặc định 1"
                            }
                            .addOnFailureListener { e ->
                                Log.e("Firestore", "❌ Lỗi thêm: ${e.message}")
                            }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (editingProduct != null) "CẬP NHẬT SẢN PHẨM" else "THÊM SẢN PHẨM")
            }

            // Nếu đang sửa → nút Hủy
            if (editingProduct != null) {
                Spacer(Modifier.height(8.dp))
                OutlinedButton(
                    onClick = {
                        editingProduct = null
                        newName = ""
                        newPrice = ""
                        newType = ""
                        newImageUrl = ""
                        selectedImageLabel = "Ảnh mặc định 1"
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Red)
                ) {
                    Text("HỦY CHỈNH SỬA")
                }
            }

            Spacer(Modifier.height(20.dp))
            Divider()
            Spacer(Modifier.height(10.dp))

            // ----- Danh sách sản phẩm -----
            Text("Danh sách sản phẩm:", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(8.dp))

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                products.forEach { p ->
                    ProductAdminItem(
                        product = p,
                        onEditClicked = { prod ->
                            // 🔹 Khi bấm Sửa, đưa dữ liệu lên form
                            editingProduct = prod
                            newName = prod.name
                            newPrice = prod.price.toString()
                            newType = prod.type
                            newImageUrl = prod.imageUrl
                        },
                        onDeleteClicked = { prod ->
                            if (prod.id.isNotBlank()) {
                                db.collection("products").document(prod.id).delete()
                            }
                        }
                    )
                    Divider()
                }
            }
        }
    }
}

@Composable
fun ProductAdminItem(
    product: Product,
    onEditClicked: (Product) -> Unit,
    onDeleteClicked: (Product) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text("Tên sp: ${product.name}")
            Text("Giá: ${product.price}")
            Text("Loại: ${product.type}")
            if (product.imageUrl.isNotBlank()) {
                Image(
                    painter = rememberAsyncImagePainter(product.imageUrl),
                    contentDescription = "Ảnh sản phẩm",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp)
                )
            }
        }
        IconButton(onClick = { onEditClicked(product) }) {
            Icon(Icons.Default.Edit, contentDescription = "Sửa")
        }
        IconButton(onClick = { onDeleteClicked(product) }) {
            Icon(Icons.Default.Delete, contentDescription = "Xóa", tint = Color.Red)
        }
    }
}
