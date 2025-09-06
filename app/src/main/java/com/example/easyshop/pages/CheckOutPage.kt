package com.example.easyshop.pages

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.easyshop.AppUtil
import com.example.easyshop.GlobalNavigation
import com.example.easyshop.model.ProductModel
import com.example.easyshop.model.UserModel
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.firestore

@Composable
fun checkOutPage(modifier : Modifier){
    //we need to get the products in cart page(per user) we get the userModel

    val userModel = remember {
        mutableStateOf(UserModel())
    }
    //we also need to get list of items inorder to access price and calculate since price is not in UserModel
    val productList = remember{
        mutableStateListOf(ProductModel())
    }
    val subTotal = remember {
        mutableStateOf(0f)
    }
    val discount = remember{
        mutableStateOf(0f)
    }
    val total = remember{
        mutableStateOf(0f)
    }
    val tax = remember{
        mutableStateOf(0f)
    }

    //go through each item multiply it with the quantity then keep updating
    fun calculateAndAssign(){
        productList.forEach { item->
            if(item.actualPrice.isNotEmpty()){
                val qty = userModel.value.cartItems[item.id] ?:0
                subTotal.value += item.actualPrice.toFloat() * qty
            }
        }
        discount.value = subTotal.value * (AppUtil.getDiscountPercentage())/100;
        tax.value = subTotal.value * (AppUtil.getTaxPercentage())/100;
        //format the total value to have two value
        total.value = "%.2f".format(subTotal.value - (discount.value) + (tax.value)).toFloat()
    }

    LaunchedEffect(key1 = Unit){
        Firebase.firestore.collection("users")
            .document(FirebaseAuth.getInstance().currentUser?.uid!!)
            .get().addOnCompleteListener {
                if(it.isSuccessful){
                    val result = it.result.toObject(UserModel::class.java)
                    if(result!=null){
                        userModel.value = result
                        //once we get the model we then query firebase
                        Firebase.firestore.collection("data")
                            .document("stock").collection("products")
                            .whereIn("id",userModel.value.cartItems.keys.toList()) //gets a list of all the items(products we have in the cart)
                            .get().addOnCompleteListener { task ->
                                if(task.isSuccessful){
                                    val resultProducts = task.result.toObjects(ProductModel::class.java)
                                    productList.addAll(resultProducts)
                                    calculateAndAssign()
                                }
                            }
                    }
                }
            }
    }
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ){
        Text(
            text = "Check  Out",
            style = TextStyle(
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
        )
        Spacer(modifier  =Modifier.height(16.dp))
        Text(
            text = "Deliver to : ", fontWeight = FontWeight.SemiBold
        )
        Text(
            text = userModel.value.address?:"No address Entered Yet"
        )
        HorizontalDivider() //horizontal line
        Spacer(modifier = Modifier.height(8.dp))
        RowCheckoutItems("SubTotal", value = subTotal.value.toString())
        Spacer(modifier = Modifier.height(8.dp))
        RowCheckoutItems("Discount(-)", value = subTotal.value.toString())
        Spacer(modifier = Modifier.height(8.dp))
        RowCheckoutItems("Tax(+)", value = subTotal.value.toString())
        HorizontalDivider()
        Spacer(modifier  =Modifier.height(16.dp))
        Text (
            modifier = Modifier.fillMaxWidth(),
            text = "To Pay",
            style = TextStyle(
               textAlign = TextAlign.Center,
            )
        )
        Text (
            modifier = Modifier.fillMaxWidth(),
            text = "$${total.value}",
            style = TextStyle(
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
        )
        Spacer(modifier  =Modifier.height(16.dp))

        Button(onClick = {
            AppUtil.startPayment(1F)
        },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)

        ) {
            Text(text = "Pay now")
        }
    }
}

@Composable
fun RowCheckoutItems(title : String,value :String) {
    Row(
       modifier  = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ){
        Text(text = title,
            style = TextStyle(
                fontSize =  20.sp,
                fontWeight = FontWeight.SemiBold
            )
            )
        Text (text = "$$value",
            style = TextStyle(
                fontSize = 20.sp,
            )
            )

    }
}
