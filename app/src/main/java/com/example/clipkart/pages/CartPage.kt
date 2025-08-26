package com.example.clipkart.pages

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.clipkart.AppUtil.removeFromCart
import com.example.clipkart.components.CartItemView
import com.example.clipkart.model.UserModel
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.firestore

@Composable
fun CartPage(modifier: Modifier = Modifier) {
    var context = LocalContext.current
    val userModel = remember { mutableStateOf(UserModel()) }
    val userDoc = Firebase.firestore.collection("user")
        .document(FirebaseAuth.getInstance().currentUser?.uid!!)
        .get().addOnCompleteListener {
            if (it.isSuccessful) {
                val result = it.result.toObject(UserModel::class.java)
                if (result != null) {
                    userModel.value = result
                }
            }
        }
    Column(modifier = modifier.fillMaxSize()) {
        Text("Your Cart",
            modifier = Modifier.padding(16.dp),
            style = TextStyle(
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
        ))
        LazyColumn {
            items(userModel.value.cartItem.toList()) {(productId,qty)->
                CartItemView(productID = productId, qty = qty , onRemove = {
                    removeFromCart(productId = productId, context = context)
                })
            }
        }

    }
}