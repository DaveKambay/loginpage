package com.example.loginpage

import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Handling screen padding for modern phones
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 1. Link the XML views to Kotlin variables
        val emailInput = findViewById<EditText>(R.id.etEmail)
        val passwordInput = findViewById<EditText>(R.id.etPassword)
        val rememberCheckBox = findViewById<CheckBox>(R.id.cbRemember)
        val loginButton = findViewById<Button>(R.id.btnLogin)

        // 2. Make the button do something when clicked
        loginButton.setOnClickListener {
            // Get the text the user typed
            val email = emailInput.text.toString()
            val password = passwordInput.text.toString()
            val isChecked = rememberCheckBox.isChecked

            // Check if the user left the email empty
            if (email.isEmpty()) {
                Toast.makeText(this, "Please enter an email", Toast.LENGTH_SHORT).show()
            } else {
                // Show a success message with the collected info
                val message = "Login Successful for: $email"
                Toast.makeText(this, message, Toast.LENGTH_LONG).show()
            }
        }
    }
}