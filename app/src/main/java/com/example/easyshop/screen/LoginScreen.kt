package com.example.easyshop.screen

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.navigation.compose.rememberNavController

import androidx.compose.ui.unit.dp
import com.example.easyshop.R
import androidx.navigation.NavHostController
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.LocalContext

import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.easyshop.AppUtil
import com.example.easyshop.viewmodel.AuthViewModel



@Composable
fun LoginScreen(modifier: Modifier = Modifier ,
               navController: NavHostController , authViewModel : AuthViewModel = viewModel()
) {

    var email by remember {
        mutableStateOf("")
    }
    var password by remember {
        mutableStateOf("")
    }

    var context = LocalContext.current

    var isLoading by remember {
        mutableStateOf(false)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),

    ) {
        Text(
            text = "Welcome back",
            modifier = Modifier.fillMaxWidth(),

            style = TextStyle(
                fontSize = 30.sp,
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            ),
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = "sign it to  account",
            modifier = Modifier
                .fillMaxWidth(),
            style = TextStyle(
                fontSize = 22.sp,
                textAlign = TextAlign.Center
            )
        )
        Spacer(modifier = Modifier.height(20.dp))
        Image(
            painter = painterResource(R.drawable.signup),
            contentDescription = "Banners",
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
        )
        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text(text = "Email Address") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text(text = "Password") },
            modifier = Modifier.fillMaxWidth(),
            visualTransformation = PasswordVisualTransformation() //prevents visibility
        )
        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                isLoading = false;
                if (email.isNotBlank() && password.isNotBlank()) {
                    authViewModel.login(email, password) { boolean, errorMessage ->
                        if (boolean) {
                            isLoading = true;
                            navController.navigate("home") {
                                popUpTo("auth") {
                                    inclusive = true
                                }
                            }
                        } else {
                          //  isLoading = true;
                            AppUtil.showToast(context, errorMessage.toString())
                            email = ""
                            password = ""
                        }
                    }
                }
            },
            enabled = !isLoading,
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)

        ) {
            Text(text = if(isLoading )"Logging in " else "Login ", fontSize = 22.sp)
        }
    }
}



