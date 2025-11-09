package com.maha.dontuz

import android.content.Context
import com.google.firebase.firestore.FirebaseFirestore

class Repository(context: Context) {
    private val db = FirebaseFirestore.getInstance()
    private val sharedPref = SharedPrefManager(context)

    /* Fetch latest PIN from Firebase (adminPins collection, document "admin")*/
    fun fetchAdminPin(callback: (String?) -> Unit) {
        db.collection("adminPins") /* "adminPins" collection select karna "ka matlab hai Firebase ke database me 'adminPins' collection ko access karna.”"*/
            .document("admin")  /* "admin" document select karna*/
            .get()  /* Document ko read karna (fetch)*/
            .addOnSuccessListener { doc ->  /* Agar fetch successful ho jaye*/
                if (doc.exists()) { /* Check karna ki document exist karta hai ya nahi */
                    val pin = doc.getString("pin") /* Document me field "pin" get karna */
                    callback(pin) /*Firestore se milne wala pin is function ko bhej diya.*/
                } else callback(null) /* Agar document exist nahi karta → null return */
            }
            .addOnFailureListener { callback(null) } /* Agar fetch fail ho jaye → null return*/
    }

    /* Save logged-in PIN locally using SharedPref */
    fun saveUser(pin: String) {
        val user = UserModel(pin = pin) /* UserModel object create karna sirf PIN ke saath*/
        sharedPref.saveUser(user)  /* SharedPref me save karna*/
    }

    fun getUser(): UserModel? = sharedPref.getUser() /*Get saved user (PIN) from SharedPref*/


}