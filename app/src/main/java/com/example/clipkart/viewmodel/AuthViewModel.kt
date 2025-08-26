package com.example.clipkart.viewmodel

import androidx.lifecycle.ViewModel
import com.example.clipkart.model.UserModel
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore

class AuthViewModel : ViewModel() {
    private val auth = Firebase.auth

    private val firestore = Firebase.firestore
    fun login(email: String, password: String, onResult :(Boolean, String?) -> Unit) {
        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener {
                if (it.isSuccessful) {
                    onResult(true, null)
                } else {
                    onResult(false, it.exception?.localizedMessage)
                }
            }
    }
    fun signup(email: String, name: String, password: String, onResult :(Boolean, String?) -> Unit) {
        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener {
                if (it.isSuccessful) {
                    val usrId = it.result?.user?.uid
                    val userModel = UserModel(name, email, usrId!!)
                    firestore.collection("user").document(usrId)
                        .set(userModel).addOnCompleteListener { dpTask ->
                            if (dpTask.isSuccessful) {
                                onResult(true, null)
                            } else {
                                onResult(false, "Something went wrong")
                            }
                        }
                } else {
                    onResult(false, it.exception?.localizedMessage)
                }
            }
    }
}