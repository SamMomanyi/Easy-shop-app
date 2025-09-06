package com.example.easyshop.pages

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.easyshop.model.ProductModel
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import com.tbuonomo.viewpagerdotsindicator.compose.DotsIndicator
import com.tbuonomo.viewpagerdotsindicator.compose.model.DotGraphic
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.ui.platform.LocalContext
import com.example.easyshop.AppUtil
import com.example.easyshop.components.productDetailsView
import com.tbuonomo.viewpagerdotsindicator.compose.type.WormIndicatorType

@Composable
 fun ProductDetailsPage(modifier: Modifier = Modifier, productId: String) {
//    Text(text = "Product received is ${productId}")
//
//    //we can know get the info of the product using product ID
//    var product by remember {
//        mutableStateOf(ProductModel())
//    }
//
//    var context = LocalContext.current
//    LaunchedEffect(key1 = Unit) {
//        Firebase.firestore.collection("data")
//            .document("stock").collection("products")
//            .document(productId).get()
//            .addOnCompleteListener {
//                if (it.isSuccessful) {
//                    //this way we convert the result into a  product model object
//                    var result = it.result.toObject(ProductModel::class.java)
//                    result?.let {
//                        product = it
//                    }
//                }
//            }
//    }
//    //test with Text(text = product.toString())
//
//    Column(
//        modifier = modifier
//            .fillMaxSize()
//            .padding(16.dp)
//            //if we have very long items
//            .verticalScroll(rememberScrollState())
//    ) {
//        Text(
//            text = product.title,
//            style = TextStyle(
//                fontSize = 28.sp,
//                fontWeight = FontWeight.Bold
//            ),
//            modifier = Modifier.padding(8.dp)
//        )
//        //we will show the multiple images using dotsIndicator
//        Spacer(modifier = Modifier.height(10.dp))
//
//        Column {
//            val pagerState = rememberPagerState() {
//                //images is an array
//                product.images.size
//            }
//            HorizontalPager(
//                state = pagerState,
//                pageSpacing = 24.dp
//            ) {
//                AsyncImage(
//                    model = product.images.get(it),
//                    contentDescription = "Product images",
//                    modifier = Modifier
//                        //if images are of different height and change according to height
//                        .height(220.dp)
//                        .fillMaxWidth()
//                        .clip(RoundedCornerShape(16.dp))
//
//                )
//            }
//
//            Spacer(modifier = Modifier.height(10.dp))
//
//            DotsIndicator(
//                dotCount = product.images.size,
//                type = WormIndicatorType(
//                    //WormIndicatorType(
//                    DotGraphic(
//                        size = 6.dp,
//                        color = MaterialTheme.colorScheme.primary
//                    )
//                ),
//                pagerState = pagerState,
//            )
//            Spacer(modifier = Modifier.width(8.dp))
//        }
//
//        Row(
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(8.dp),
//            verticalAlignment = Alignment.CenterVertically
//        ) {
//            Text(
//                text = "$" + product.price,
//                style = TextStyle(
//                    textDecoration = TextDecoration.LineThrough,
//                    fontSize = 16.sp
//                )
//            )
//            Spacer(modifier = Modifier.width(8.dp))
//            Text(
//                text = "$" + product.actualPrice,
//                fontSize = 20.sp,
//                fontWeight = FontWeight.SemiBold
//            )
//            Spacer(modifier = Modifier.weight(1f))
//            IconButton(
//                onClick = { }
//            ) {
//                Icon(
//                    imageVector = Icons.Default.FavoriteBorder,
//                    contentDescription = "Add to favourite"
//                )
//            }
//        }
//
//        Spacer(modifier = Modifier.width(8.dp))
//
//        Button(
//            onClick = {
//                AppUtil.addItemToCart(context,productId)
//            },
//            modifier = Modifier
//                .fillMaxWidth()
//                .height(50.dp)
//        ) {
//            Text(text = "Add to Cart")
//        }
//
//        Spacer(modifier = Modifier.width(16.dp))
//        Text(
//            text = "Product description : ",
//            style = TextStyle
//                (
//                fontWeight = FontWeight.Bold,
//                fontSize = 18.sp
//            )
//        )
//        Spacer(modifier = Modifier.width(8.dp))
//        Text(text = product.description, fontSize = 16.sp)
//        //we can also create a map for author details with keys(in firebase) field->key
//        Spacer(modifier = Modifier.width(16.dp))
//
//            Text(
//                text = "Other Details: ",
//                style = TextStyle
//                    (
//                    fontWeight = FontWeight.Bold,
//                    fontSize = 18.sp
//                )
//            )
//
//        Spacer(modifier = Modifier.width(8.dp))
//
//        product.otherDetails.forEach { (key,value) ->
//            Row(
//                modifier = Modifier.fillMaxWidth().padding(4.dp)
//            ){
//                Text(text = "$key : ", fontSize = 16.sp,fontWeight = FontWeight.SemiBold)
//                Text(text = value, fontSize = 16.sp)
//            }
//        }
//    }
     productDetailsView(modifier = Modifier,productId)
}