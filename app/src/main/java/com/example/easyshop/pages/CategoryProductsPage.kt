package com.example.easyshop.pages

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.material3.Text
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.unit.dp
import com.example.easyshop.components.ProductItemView
import com.example.easyshop.model.ProductModel
import com.google.android.play.integrity.internal.c
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore

@Composable
fun CategoryProductsPage(modifier : Modifier = Modifier,categoryId : String){
    val productsList = remember{
        mutableStateOf<List<ProductModel>>(emptyList())
    }
    LaunchedEffect (key1 = Unit){
        Firebase.firestore.collection("data")
            .document("stock").collection("products") //we add one more parameter to get products with the category id
            //match with the category field is category with the category id
            .whereEqualTo("category",categoryId)
            .get().addOnCompleteListener() {
                if(it.isSuccessful){
                    val resultList = it.result.documents.mapNotNull { doc->
                        doc.toObject(ProductModel::class.java)
                    }
                    productsList.value = resultList
                }
            }
    }
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
        .padding(16.dp)
    ){
        //we use chunked to get two items in a row at once productsList.value.chunked(2)
        items(productsList.value.chunked(2)){rowItems->
            Row{
                //Text(text = rowItems.toString())
                rowItems.forEach {
                    //weight to give equal space to both of them
                    ProductItemView(product = it, modifier = Modifier.weight(1f))
                }
                //if only one item give space to spacer,give second item space to spacer
                if(rowItems.size==1){
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}
