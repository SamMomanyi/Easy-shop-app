package com.example.easyshop.screen

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.easyshop.R
import com.example.easyshop.viewmodel.AuthViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController

import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.easyshop.AppUtil
import com.example.easyshop.ui.theme.DeepNavy
import com.example.easyshop.ui.theme.SkyBlue
import com.example.easyshop.ui.theme.SoftYellow
import com.example.easyshop.ui.theme.SteelBlue
import org.intellij.lang.annotations.JdkConstants.HorizontalAlignment


@Composable
fun SignupScreen(
    modifier: Modifier = Modifier,
    navController: NavHostController, authViewModel: AuthViewModel = viewModel()
) {
    var email by remember { mutableStateOf("") }
    var name by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var context = LocalContext.current
    var isLoading by remember { mutableStateOf(false) }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                color = SkyBlue
            ),
        contentAlignment = Alignment.Center

    ) {
        Image(
            painter = painterResource(
                R.drawable.shopping_background,
            ),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .matchParentSize()
                .then(Modifier),
            colorFilter = ColorFilter.tint(SkyBlue.copy(alpha = 0.5f), blendMode = BlendMode.Darken)
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(32.dp),

            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally

        ) {
            Text(
                text = "Hello there",
                modifier = Modifier.fillMaxWidth(),
                style = TextStyle(
                    fontSize = 30.sp,
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.ExtraBold,
                    textDecoration = TextDecoration.Underline,
                    textAlign = TextAlign.Center,
                    color = Color.White
                ),
            )
            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Create an account",
                modifier = Modifier.fillMaxWidth(),
                style = TextStyle(
                    fontSize = 22.sp,
                    color = SteelBlue,
                    textAlign = TextAlign.Center
                )
            )



            Box(
                modifier = Modifier
//                .background(
//                    color = SkyBlue,
//                    shape = RoundedCornerShape(10.dp)
//                )
                    //.wrapContentSize()
                    .align(
                        alignment = Alignment.CenterHorizontally,
                    )
                    .size(
                        500.dp, 320.dp
                    )
            ) {
                Column() {
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = {
                            Text(
                                text = "Email Address",
                                color = Color.White
                            )
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                            .background(
                                Color.Transparent.copy(alpha = 0.4F),
                                shape = RoundedCornerShape(60.dp)
                            ),
                        trailingIcon = {
                            Icon(
                                Icons.Default.Email,
                                contentDescription = "Email"
                            )
                        },
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent
                        ),
                        textStyle = TextStyle(
                            color = Color.White,
                            fontSize = 25.sp,
                            fontWeight = FontWeight.Bold
                        ),
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = {
                            Text(
                                text = "Full name",
                                color = Color.White
                            )
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                            .background(
                                Color.Transparent.copy(alpha = 0.4F),
                                shape = RoundedCornerShape(60.dp)
                            ),
                        trailingIcon = {
                            Icon(
                                Icons.Default.Person,
                                contentDescription = "Name"
                            )
                        },
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent

                        ),
                        textStyle = TextStyle(
                            color = Color.White,
                            fontSize = 20.sp
                        ),
                        )

                    Spacer(modifier = Modifier.height(10.dp))

                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = {
                            Text(
                                text = "Password",
                                color = Color.White
                            )
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                            .background(
                                Color.Transparent.copy(alpha = 0.4F),
                                shape = RoundedCornerShape(60.dp)
                            ),
                        trailingIcon = {
                            Icon(
                                Icons.Default.Lock,
                                contentDescription = "Email"
                            )
                        },
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent
                        ),
                        textStyle = TextStyle(
                            color = Color.White,
                            fontSize = 20.sp
                        ),

                        visualTransformation = PasswordVisualTransformation() //prevents visibility
                    )
                    Spacer(modifier = Modifier.height(30.dp))

                    Button(
                        onClick =
                            {
                                if(email.isNotBlank() && name.isNotBlank() && password.isNotBlank()){
                                isLoading = true
                                authViewModel.signup(email, name, password) {
                                    //pass parameters to the call back function when async task is done we check?
                                        success, errorMessage ->
                                    //we create a util class so we can use it anywhere
                                    if (success) {
                                        isLoading = false
                                        navController.navigate("home") {
                                            popUpTo("auth") { //prevents as from going back to signup screen and home screen,(stack is cleared)
                                                inclusive = true
                                            }
                                        }
                                    } else {
                                        isLoading = false
                                        AppUtil.showToast(
                                            context,
                                            errorMessage ?: "Something went wrong"
                                        )
                                    }
                                }
                            }},
                        enabled = !isLoading,
                        modifier = Modifier
                            .fillMaxWidth(0.8F)
                            .height(60.dp)
                            .align(Alignment.CenterHorizontally),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = DeepNavy
                        )

                    ) {
                        Text(
                            text = if (isLoading) {
                                "creating account "
                            } else "SIGN UP",
                            style = TextStyle(
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        )
                    }
                }
            }
        }
    }

}

@Composable
fun OutlineTextField(

){

}

