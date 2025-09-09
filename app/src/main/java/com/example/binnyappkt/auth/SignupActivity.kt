package com.example.binnyappkt.auth

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.binnyappkt.R
import com.google.firebase.auth.FirebaseAuth

class SignupActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_signup)

        auth = FirebaseAuth.getInstance()

        // UI References
        val emailEditText = findViewById<EditText>(R.id.editTextEmail)
        val passwordEditText = findViewById<EditText>(R.id.editTextPassword)
        val signupButton = findViewById<Button>(R.id.btnSignup)
        val loginLink = findViewById<TextView>(R.id.textViewLoginLink)

        signupButton.setOnClickListener {
            val email = emailEditText.text.toString().trim()
            val password = passwordEditText.text.toString().trim()

            // --- Validation ---
            when {
                email.isEmpty() -> {
                    emailEditText.error = "Please enter your email"
                    emailEditText.requestFocus()
                }

                password.isEmpty() -> {
                    passwordEditText.error = "Please enter your password"
                    passwordEditText.requestFocus()
                }

                password.length < 6 -> {
                    passwordEditText.error = "Password must be at least 6 characters"
                    passwordEditText.requestFocus()
                }

                else -> {
                    // Firebase Create User
                    auth.createUserWithEmailAndPassword(email, password)
                        .addOnCompleteListener { task ->
                            if (task.isSuccessful) {
                                Toast.makeText(this, "Signup successful!", Toast.LENGTH_SHORT).show()
                                // Redirect to LoginActivity
                                val intent = Intent(this, LoginActivity::class.java)
                                startActivity(intent)
                                finish()
                            } else {
                                Toast.makeText(this, "Signup failed: ${task.exception?.message}", Toast.LENGTH_LONG).show()
                            }
                        }
                }
            }
        }

        // Go to Login
        loginLink.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}