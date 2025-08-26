package com.example.clipkart.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.clipkart.R

@Composable
fun AuthScreen(modifier: Modifier = Modifier, navController : NavHostController) {
    Column (modifier = modifier.fillMaxSize().padding(18.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {
        Image(painter = painterResource(R.drawable.authpng),"Banner Image",
            modifier = Modifier.fillMaxWidth().height(200.dp))
        Text(text = "Welcome to Clipkart", modifier = Modifier.padding(top = 16.dp), style = TextStyle(
            fontSize = 24.sp,
            fontWeight = FontWeight.SemiBold,
            color = androidx.compose.ui.graphics.Color(0xFF4270EF)
        ))
        Text(text = "Please sign in to continue", modifier = Modifier.padding(top = 8.dp))
        Spacer(modifier = Modifier.height(24.dp))
        Button({
            // Handle sign-in action here
            navController.navigate("login")
        }, modifier = Modifier.fillMaxWidth().height(60.dp)) {
            Text(
                text = "Login to Clipkart",
                style = TextStyle(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            )
        }
        Spacer(modifier = Modifier.height(10.dp))

        Text(text = "or", style = TextStyle(fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold)
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedButton(onClick = {
                navController.navigate("signup")
        }, modifier = Modifier.fillMaxWidth().height(60.dp)) {
            Text("Sign Up",
                style = TextStyle(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            )
        }
    }
}