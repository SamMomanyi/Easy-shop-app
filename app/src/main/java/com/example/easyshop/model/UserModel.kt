package com.example.easyshop.model

data class UserModel(
    //we will store only name and email , it is not good to store password since it is handled by authentication
    val name: String ="",
    val email : String="",
    val uid : String="",
    //later on added cartquantity for every user
    //string is the productId, long is the value
    val cartItems: Map<String,Long> = emptyMap(),
    val address : String = "",
)
