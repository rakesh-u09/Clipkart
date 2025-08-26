package com.example.clipkart.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.clipkart.model.ProductModel
import com.google.firebase.firestore.firestore
import com.google.firebase.Firebase
import kotlinx.coroutines.tasks.await

@Composable
fun CartItemView(
    modifier: Modifier = Modifier,
    productID: String,
    qty: Long,
    onQtyChange: (Long) -> Unit = {},
    onRemove: () -> Unit = {}
) {
    var product by remember { mutableStateOf<ProductModel?>(null) }
    var loading by remember { mutableStateOf(true) }

    // ✅ Load product details (coroutine style)
    LaunchedEffect(productID) {
        loading = true
        val snapshot = Firebase.firestore.collection("data")
            .document("stocks")
            .collection("products")
            .document(productID)
            .get()
            .await()

        product = snapshot.toObject(ProductModel::class.java)
        loading = false
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp, horizontal = 6.dp),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // 🔹 Product Image
            AsyncImage(
                model = product?.images?.firstOrNull() ?: "",
                contentDescription = product?.title ?: "Product",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant)
            )

            Spacer(modifier = Modifier.width(12.dp))

            // 🔹 Product Info
            Column(modifier = Modifier.weight(1f)) {
                if (loading) {
                    Text("Loading...", style = MaterialTheme.typography.bodyMedium)
                } else {
                    Text(
                        text = product?.title ?: "Unknown",
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Bold,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "₹${product?.price ?: "-"}",
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        product?.actualPrice?.takeIf { it.isNotEmpty() }?.let {
                            Text(
                                text = "₹$it",
                                style = MaterialTheme.typography.bodySmall,
                                textDecoration = TextDecoration.LineThrough,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // 🔹 Quantity Controls
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = { if (qty > 1) onQtyChange(qty - 1) },
                        enabled = !loading
                    ) {
                        Icon(Icons.Default.Clear, contentDescription = "Decrease")
                    }

                    Text(
                        text = qty.toString(),
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(horizontal = 8.dp)
                    )

                    IconButton(
                        onClick = { onQtyChange(qty + 1) },
                        enabled = !loading
                    ) {
                        Icon(Icons.Default.Add, contentDescription = "Increase")
                    }

                    Spacer(modifier = Modifier.weight(1f))

                    TextButton(
                        onClick = { onRemove() },
                        enabled = !loading
                    ) {
                        Text("Remove", color = MaterialTheme.colorScheme.error)
                    }
                }
            }
        }
    }
}
