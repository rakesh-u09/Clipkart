package com.example.clipkart.pages

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.clipkart.AppUtil.addToCart
import com.example.clipkart.model.ProductModel
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import com.tbuonomo.viewpagerdotsindicator.compose.DotsIndicator
import com.tbuonomo.viewpagerdotsindicator.compose.model.DotGraphic
import com.tbuonomo.viewpagerdotsindicator.compose.type.ShiftIndicatorType


@Composable
fun ProductDetailsPage(
    modifier: Modifier = Modifier,
    productId: String?
) {
    var product by remember { mutableStateOf(ProductModel()) }
    var context = LocalContext.current
    LaunchedEffect(productId) {
        productId?.let { id ->
            Firebase.firestore.collection("data")
                .document("stocks")
                .collection("products")
                .document(id).get()
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        task.result.toObject(ProductModel::class.java)?.let { result ->
                            product = result
                        }
                    }
                }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        // 🔹 Image Pager
        val pagerState = rememberPagerState { product.images.size }
        Box(modifier = Modifier.fillMaxWidth()) {
            HorizontalPager(
                state = pagerState,
                pageSpacing = 16.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(400.dp)
            ) { page ->
                AsyncImage(
                    model = product.images.getOrNull(page) ?: "",
                    contentDescription = product.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp))
                )
            }

            // 🔹 Pager Dots Indicator
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(12.dp)
            ) {
                if (product.images.isNotEmpty()) {
                    DotsIndicator(
                        dotCount = product.images.size,
                        pagerState = pagerState,
                        type = ShiftIndicatorType(
                            DotGraphic(
                                color = MaterialTheme.colorScheme.primary,
                                size = 6.dp
                            )
                        )
                    )
                }
            }
        }

        Text(
            text = product.title,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Bold,
            fontSize = 28.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding( 10.dp)
        )
        Row (
            modifier = Modifier.fillMaxWidth().padding(10.dp),
            verticalAlignment =  Alignment.CenterVertically
        ) {
            Column {
                Text("₹" + product.price,
                    fontSize= 18.sp,
                    style = TextStyle(textDecoration = TextDecoration.LineThrough))
                Spacer(modifier = Modifier.height(5.dp))
                Text("₹" + product.actualPrice,
                    fontSize= 18.sp,
                    fontWeight = FontWeight.SemiBold)
            }
            Spacer(modifier = Modifier.weight(1f))
            IconButton(onClick = {}) {
                Icon(imageVector = Icons.Default.FavoriteBorder, contentDescription = "cart")
            }
        }

        Button(
            onClick = {
                addToCart( product.id , context)
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp)
                .height(50.dp)
        ) {
            Text(
                text = "Add to Cart",
                fontSize = 16.sp
            )
        }

        Spacer(modifier = Modifier.height(10.dp))
        Text("Product Description:",
            fontWeight = FontWeight.SemiBold,
            fontSize = 18.sp,
            modifier = Modifier.padding(10.dp)
        )
        Text(product.description,
            fontWeight = FontWeight.Normal,
            fontSize = 12.sp,
            modifier = Modifier.padding(10.dp)
        )

    }
}
