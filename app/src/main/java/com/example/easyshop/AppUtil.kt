package com.example.easyshop

import android.content.Context
import android.util.Log
import android.widget.Toast
import com.androidstudy.daraja.Builder
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.firestore
import com.androidstudy.daraja.Daraja
import com.androidstudy.daraja.callback.DarajaResult
import com.androidstudy.daraja.data.model.AccessToken
import com.androidstudy.daraja.util.TransactionType
import com.google.ai.edge.litert.Environment

object AppUtil {
   // lateinit var daraja : Daraja
    fun showToast(
        context: Context, message: String
    ) {
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
    }
    //we create a static function in util class that we will use every where

    fun addItemToCart(context: Context, productId: String) {
        //to get the data we will query the user doc
        //users collection->
        val userDoc = Firebase.firestore.collection("users")
            //we are not getting userModel but userDoc since we want to update it also
            //if we just wanted to get the data and dispaly it then we would get userModel
            .document(FirebaseAuth.getInstance().currentUser?.uid!!) //it can be null but since user has already logged in it cannot be null

        userDoc.get().addOnCompleteListener {
            if (it.isSuccessful) {
                //we get cartItems as a map of : if no cart items we get it as an empty map
                val currentCart = it.result.get("cartItems") as? Map<String, Long> ?: emptyMap()
                //when we click on every product it will send it's product id (through parameter) we will check if there->+1 : 1
                //check if currentQuantity is there
                val currentQuantity = currentCart[productId] ?: 0
                val updatedQuantity = currentQuantity + 1
                //we will then map the cartItem's productId to updatedQuantity
                //if no we create a new map
                val updatedCart = mapOf("cartItems.$productId" to updatedQuantity)
                //now we can update the value in firestore using .update

                userDoc.update(updatedCart)
                    .addOnCompleteListener {
                        if (it.isSuccessful) {
                            showToast(context, "Item added to the cart")
                        } else {
                            showToast(context, "Failed adding item to the cart")
                        }
                    }
            }
        }
    }

    fun removeFromCart(context: Context, productId: String,removeAll : Boolean = false) {
        val userDoc = Firebase.firestore.collection("user")
            .document(FirebaseAuth.getInstance().currentUser?.uid!!)

        userDoc.get().addOnCompleteListener {
            if (it.isSuccessful) {
                val currentCart = it.result.get("cartItems") as? Map<String, Long> ?: emptyMap()
                val currentQuantity = currentCart[productId] ?: 0
                val updatedQuantity = currentQuantity - 1

                val updatedCart =
                    if (updatedQuantity <= 0 || removeAll)
                        mapOf("cartItems.${productId}" to FieldValue.delete())
                    else
                        mapOf("cartItems.${productId} " to updatedQuantity)

                userDoc.update(updatedCart)
                    .addOnCompleteListener {
                        if (it.isSuccessful) {
                            showToast(context, "Item removed from cart")
                        } else {
                            showToast(context, "Failed removing item from cart")
                        }
                    }
            }
        }
    }
    //overall function to prevent use of hardcoded text
    fun getDiscountPercentage() :Float{
        return 10.0f
    }

    fun getTaxPercentage() : Float{
        return 13.0f
    }

    fun mpesaApi() : String{
        return "TYDDqbByVqGnGGHGI97xdbq4lEmrT6fLETUOmD9OIvt525b4"
    }

    fun startPayment(amount: Float) {
        // configure daraja first
        Daraja.builder(apiKeys.consumerKey, apiKeys.consumerSecret)
            .setBusinessShortCode(apiKeys.shortCode)
            .setPassKey(apiKeys.passKey)
            .setTransactionType(TransactionType.CustomerPayBillOnline)
            .setCallbackUrl("https://mydummyurl.com/callback")
            .setEnvironment(Environment.SANDBOX) // <-- add this
            .build()

        stkPush(amount = amount)
    }


    fun stkPush(amount: Float){
        //Step1 : Get Access Token
        Daraja.getAccessToken {
            result : DarajaResult<AccessToken> ->
            when(result) {
                //get the access token
                is DarajaResult.Success -> {
                    val accessToken = result.value.access_token
                    Log.d("Daraja", "Access token: $accessToken")

                    Daraja.initiatePayment(
                        token = accessToken,
                        phoneNumber = "254708374149", //test number,
                        amount = amount.toString(),
                        accountReference = "Test123",
                        description = "Payment for goods",
                    ){
                        payResult ->
                        when(payResult){
                            is DarajaResult.Success -> {
                                Log.d("Daraja", "Payment Success: ${payResult.value}")
                            }
                            is DarajaResult.Failure ->{
                                Log.e("Daraja", " Payment error")
                            }
                        }
                    }
                }

                is DarajaResult.Failure ->
                    Log.d("Daraja", "Failed")
            }
            }
        }
    }
