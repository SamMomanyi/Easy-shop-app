package com.example.easyshop.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.easyshop.GlobalNavigation
import com.example.easyshop.model.CategoryModel
import com.example.easyshop.ui.theme.SkyBlue
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore

@Composable
fun CategoriesView(){
    //we need to fetch the image and name data from firebase as in Banner but we are not only fetching urls but more data
    //we are not getting only a string(imageUrl)(unlike in banner view) but an object containing id,name,imageUrl
    //we then have to create another model like userModel
    val categoryList = remember{
        mutableStateOf<List<CategoryModel>>(
            emptyList()
        )
    }

    LaunchedEffect(key1 = Unit){
        //we have the collection data then the document stock then collection categories
        Firebase.firestore.collection("data")
            .document("stock").collection("categories")
            .get().addOnCompleteListener() {
                if(it.isSuccessful){
                    //since it will get the whole categories data objects we have to map each one of them one by one to CategoryModel
                    val resultList = it.result.documents.mapNotNull { doc ->
                        doc.toObject(CategoryModel::class.java)
                    }
                    categoryList.value = resultList
                }
            }
    }
    //Text(text = categoryList.value.toString())//for testing
    //we will use lazy row where a loop is used to apply one composable to each item
    LazyRow (
        horizontalArrangement =  Arrangement.spacedBy(20.dp)
    ){
        //pass items with a list not count
        items(categoryList.value){ item ->
            CategoryItem(category=item)
        }
    }
}

@Composable
fun CategoryItem(category : CategoryModel){
    //we will wrap each item in a card to make it look elevated and make it clickable
    Card(
        modifier = Modifier.size(100.dp)
        .clickable{
            GlobalNavigation.navController.navigate("categories-products/"+category.id)
    }
           ,
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ){
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxSize() //take up all space and become centered
        ){
            AsyncImage(
                model = category.imageUrl,
                contentDescription = category.name,
                modifier = Modifier
                    .size(50.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(text  = category.name, textAlign = TextAlign.Center)
        }
    }
}