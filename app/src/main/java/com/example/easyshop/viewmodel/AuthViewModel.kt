package com.example.easyshop.viewmodel

import androidx.lifecycle.ViewModel
import com.example.easyshop.model.UserModel
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore

class AuthViewModel : ViewModel() {
    //first we require firebase instance (auth) -> it is required to login and sign up but it will not store the name
    //to store the name ->firebase console and in our app create a database(firestore database)->start in test mode
    private val auth = Firebase.auth

    //we need tools -> tools->firebase->Cloud FireStore->Add the Cloud..
    private val firestore = Firebase.firestore

    fun login(email: String,password:String, onResult:(Boolean,String?) -> Unit) {
        auth.signInWithEmailAndPassword(email,password)
            .addOnCompleteListener {
                if(it.isSuccessful){
                    onResult(true,null)
                }
                else{
                    onResult(false,it.exception?.localizedMessage)
                }
            }
    }

    //we also need a callback function to return a message of error or success
    fun signup(
        email: String,
        name: String,
        password: String,
        onResult: (Boolean, String?) -> Unit  //this is a call back functions it is called when the firebase async task is done
    ) {
        //this is a asynchronous function so we need to check whether it added user or not
        auth.createUserWithEmailAndPassword(email, password)
            //we therefore use a listener which return a task and we check if successful
            .addOnCompleteListener { //listener to check creation
                if (it.isSuccessful) {
                    //when an account is created it has a unique id we get it to store user data uniquely
                    var userId = it.result?.user?.uid
                    userId?.let { uid ->
                        val userModel = UserModel(name, email, uid)//create instance of data model to store

                        //we will create a collection to save user
                        firestore.collection("users").document(uid) // use uid as the document ID
                            .set(userModel)//store the model
                           //add listeners once again to check for success or failure
                            .addOnSuccessListener {
                                onResult(true,null)
                            }
                            .addOnFailureListener { dbTask ->
                                onResult(false,dbTask.localizedMessage)
                            }
                    }
                } else {
                    //return false and message of the error
                    onResult(false, it.exception?.localizedMessage)
                }
            }
    }
}