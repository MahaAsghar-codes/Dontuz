package com.maha.dontuz

import android.os.Bundle
import android.content.Intent
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.maha.dontuz.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding /* ViewBinding variable for activity_login.xml*/
    private lateinit var repository: Repository  /* Repository to fetch/save PIN */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityLoginBinding.inflate(layoutInflater) /* Initialize ViewBinding */
        setContentView(binding.root) /* Set content view to the binding root*/
        repository = Repository(this)  /* Initialize Repository with context (for Firebase & SharedPref) */
/* Set click listener for Login button */
        binding.btnLogin.setOnClickListener {
            val enteredPin = binding.editTextPin.text.toString().trim() /* Get PIN input trim() -> remove extra space, to-string -> convert object/value to string  */

            if (enteredPin.isEmpty()) { /* Check if user entered anything*/
                Toast.makeText(this, "Please enter PIN", Toast.LENGTH_SHORT).show()
                return@setOnClickListener /* Stop execution if PIN is empty*/
            }

            // Fetch latest PIN from Firebase
            repository.fetchAdminPin { pinFromDb -> /* pinFromDb ek local variable hai jo Firebase se fetch ki hui latest PIN ko represent karta hai. */
                if (pinFromDb == null) { /* If PIN not found in Firebase*/
                    Toast.makeText(this, "Error: PIN not found in database", Toast.LENGTH_SHORT).show()
                } else if (enteredPin == pinFromDb) { /* If entered PIN matches Firebase PIN*/

                    repository.saveUser(enteredPin) /* Save logged-in PIN locally*/

                    Toast.makeText(this, "Login Successful ", Toast.LENGTH_SHORT).show()
                    startActivity(Intent(this, MainActivity::class.java))
                    finish()
                } else {
                    Toast.makeText(this, "Invalid PIN ", Toast.LENGTH_SHORT).show()
                }
            }
        }


    }
}