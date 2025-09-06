package com.example.easyshop.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.material3.Text
import androidx.compose.material3.Icon
import androidx.compose.ui.text.TextStyle
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.firestore
@Preview
@Composable
fun HeaderView(modifier: Modifier = Modifier) {
    //we will show the name of username by querying the database
    //we will call it inside a launchedEffect

    var name:String? by remember {
        mutableStateOf<String?>(null)
    }
    LaunchedEffect(Unit) {
        FirebaseAuth.getInstance().currentUser?.uid?.let {uid-> //we saved the document usind UID
            Firebase.firestore.collection("users")
                .document(uid)
                .get().addOnCompleteListener() {
                    name = it.result.get("name").toString()//we split the name and get
                }
        }
    }
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {

        Row (
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ){
            Text(text = "Welcome Back")
            name.let {
                if (it != null) {
                    Text(
                        text = it,
                        style = TextStyle(
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    )
                }
                else{
                    Text(text = "User")
                }
            }
            IconButton(onClick = { }){
                Icon(
                    imageVector = Icons.Default.Search, contentDescription = "Search"
                    , tint = Color.White,
                    modifier = Modifier.
                    align(
                        Alignment.Top
                    )
                )
            }
        }
    }
}