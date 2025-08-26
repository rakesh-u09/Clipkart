package com.example.clipkart

import android.content.Context
import android.widget.Toast
import androidx.compose.ui.layout.FirstBaseline
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.firestore

object AppUtil {
    fun showToast(context : Context, message : String) {
        Toast.makeText(context, message, Toast.LENGTH_LONG).show()
    }

    fun addToCart(productId: String, context: Context) {
        val userDoc = Firebase.firestore.collection("user")
            .document(FirebaseAuth.getInstance().currentUser?.uid!!)

        userDoc.get().addOnCompleteListener {
            if (it.isSuccessful) {
                val currentCart = it.result.get("cartItem") as? Map<String, Long> ?: emptyMap()
                val currentQuantity = currentCart[productId]?:0
                val updateCurrentQuantity = currentQuantity + 1;
                val updateCart = mapOf("cartItem.$productId" to updateCurrentQuantity)

                userDoc.update(updateCart)
                    .addOnCompleteListener {
                        if (it.isSuccessful) {
                            showToast(context, "Item added to Cart Successfully")
                        }
                        else {
                            showToast(context,"Failed adding item to cart")
                        }
                    }
            }
        }
    }

    fun removeFromCart(productId: String, context: Context) {
        val userDoc = Firebase.firestore.collection("user")
            .document(FirebaseAuth.getInstance().currentUser?.uid!!)

        userDoc.get().addOnSuccessListener { doc ->
            val currentCart = doc.get("cartItem") as? Map<String, Any> ?: emptyMap()
            val currentQuantity = (currentCart[productId] as? Long) ?: 0L

            if (currentQuantity > 1) {
                val updateCart = mapOf("cartItem.$productId" to FieldValue.increment(-1))
                userDoc.update(updateCart)
                    .addOnSuccessListener {
                        showToast(context, "Item quantity decreased")
                    }
            } else if (currentQuantity == 1L) {
                val updates = mapOf<String, Any>("cartItem.$productId" to FieldValue.delete())
                userDoc.update(updates)
                    .addOnSuccessListener {
                        showToast(context, "Item removed from cart")
                    }
            } else {
                showToast(context, "Item not in cart")
            }
        }
    }


}