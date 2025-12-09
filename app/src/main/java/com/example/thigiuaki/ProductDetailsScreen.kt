package com.example.thigiuaki

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.example.thigiuaki.model.Product
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailsScreen(
    productId: String,
    onBack: () -> Unit,
    onAddToCart: (Product, String, String) -> Unit
) {
    val db = FirebaseFirestore.getInstance()
    val auth = FirebaseAuth.getInstance()
    val userId = auth.currentUser?.uid ?: ""
    
    var product by remember { mutableStateOf<Product?>(null) }
    var selectedSize by remember { mutableStateOf("") }
    var selectedColor by remember { mutableStateOf("") }
    var quantity by remember { mutableStateOf(1) }
    var isFavorite by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(true) }

    // Load product details
    LaunchedEffect(productId) {
        db.collection("products").document(productId)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    Log.e("ProductDetails", "Error: ${error.message}")
                    isLoading = false
                    return@addSnapshotListener
                }
                
                val p = snapshot?.toObject<Product>()
                if (p != null) {
                    product = p.copy(id = snapshot.id)
                    selectedSize = p.sizes.firstOrNull() ?: ""
                    selectedColor = p.colors.firstOrNull() ?: ""
                    isLoading = false
                }
            }
    }

    // Check if product is in favorites
    LaunchedEffect(productId, userId) {
        if (userId.isNotBlank() && productId.isNotBlank()) {
            db.collection("favorites")
                .whereEqualTo("userId", userId)
                .whereEqualTo("productId", productId)
                .get()
                .addOnSuccessListener { snapshot ->
                    isFavorite = !snapshot.isEmpty
                }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Chi tiết sản phẩm") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Quay lại")
                    }
                },
                actions = {
                    if (userId.isNotBlank()) {
                        IconButton(
                            onClick = {
                                if (isFavorite) {
                                    // Remove from favorites
                                    db.collection("favorites")
                                        .whereEqualTo("userId", userId)
                                        .whereEqualTo("productId", productId)
                                        .get()
                                        .addOnSuccessListener { snapshot ->
                                            snapshot.documents.forEach { it.reference.delete() }
                                            isFavorite = false
                                        }
                                } else {
                                    // Add to favorites
                                    val favoriteData = hashMapOf(
                                        "userId" to userId,
                                        "productId" to productId,
                                        "addedAt" to com.google.firebase.Timestamp.now()
                                    )
                                    db.collection("favorites").add(favoriteData)
                                        .addOnSuccessListener { isFavorite = true }
                                }
                            }
                        ) {
                            Icon(
                                if (isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                                contentDescription = "Yêu thích",
                                tint = if (isFavorite) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            )
        },
        bottomBar = {
            if (product != null) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shadowElevation = 8.dp
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        // Quantity selector
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            IconButton(
                                onClick = { if (quantity > 1) quantity-- }
                            ) {
                                Text("-")
                            }
                            Text(
                                text = "$quantity",
                                modifier = Modifier.padding(horizontal = 16.dp),
                                style = MaterialTheme.typography.titleMedium
                            )
                            IconButton(
                                onClick = { quantity++ }
                            ) {
                                Text("+")
                            }
                        }
                        
                        Button(
                            onClick = {
                                if (product != null && selectedSize.isNotBlank() && selectedColor.isNotBlank()) {
                                    onAddToCart(product!!, selectedSize, selectedColor)
                                }
                            },
                            modifier = Modifier
                                .weight(2f)
                                .height(50.dp),
                            enabled = product != null && selectedSize.isNotBlank() && selectedColor.isNotBlank()
                        ) {
                            Text("Thêm vào giỏ")
                        }
                    }
                }
            }
        }
    ) { paddingValues ->
        if (isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else if (product == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Text("Không tìm thấy sản phẩm")
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .verticalScroll(rememberScrollState())
            ) {
                // Product Image
                if (product!!.imageUrl.isNotBlank()) {
                    Image(
                        painter = rememberAsyncImagePainter(product!!.imageUrl),
                        contentDescription = product!!.name,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(400.dp)
                    )
                }

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = product!!.name,
                        style = MaterialTheme.typography.headlineMedium
                    )
                    Spacer(Modifier.height(8.dp))
                    
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "${product!!.price.toInt()} VND",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                        if (product!!.rating > 0) {
                            Text(
                                text = "⭐ ${String.format("%.1f", product!!.rating)} (${product!!.reviewCount})",
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                    
                    Spacer(Modifier.height(16.dp))
                    
                    // Size Selection
                    Text(
                        text = "Kích thước:",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(Modifier.height(8.dp))
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        product!!.sizes.forEach { size ->
                            FilterChip(
                                selected = selectedSize == size,
                                onClick = { selectedSize = size },
                                label = { Text(size) }
                            )
                        }
                    }
                    
                    Spacer(Modifier.height(16.dp))
                    
                    // Color Selection
                    Text(
                        text = "Màu sắc:",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(Modifier.height(8.dp))
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        product!!.colors.forEach { color ->
                            FilterChip(
                                selected = selectedColor == color,
                                onClick = { selectedColor = color },
                                label = { Text(color) }
                            )
                        }
                    }
                    
                    Spacer(Modifier.height(16.dp))
                    
                    // Description
                    Text(
                        text = "Mô tả:",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = product!!.description.ifBlank { "Không có mô tả" },
                        style = MaterialTheme.typography.bodyMedium
                    )
                    
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = "Còn lại: ${product!!.stock} sản phẩm",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
            }
        }
    }
}
