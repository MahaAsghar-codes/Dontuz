package com.maha.dontuz

import android.content.Context
import com.google.gson.Gson

class SharedPrefManager(context: Context) {
    private val sharedPref = context.getSharedPreferences("UserPref", Context.MODE_PRIVATE)
    private val gson = Gson()

    fun saveUser(user: UserModel) { /*  Function: Save UserModel object locally */
        val json = gson.toJson(user) /* UserModel object ko JSON string me convert karna */
        sharedPref.edit().putString("user_data", json).apply() /*  JSON string ko SharedPreferences me save karna */
    }

    fun getUser(): UserModel? {
        val json = sharedPref.getString("user_data", null) /* SharedPreferences se saved JSON string fetch karna */
        return if (json != null) /* Agar JSON exist karta hai, ek conditional return statement hai jo check karta hai ki JSON string exist karti hai ya nahi. */
            gson.fromJson(json, UserModel::class.java)  /* JSON ko UserModel object me convert karna*/
        else null /* Agar JSON exist nahi karta → null return karna */
    }


}