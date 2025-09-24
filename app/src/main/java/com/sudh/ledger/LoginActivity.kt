package com.sudh.ledger

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var usernameField: EditText
    private lateinit var budgetField: EditText
    private lateinit var startButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login) // adjust if your XML is named differently

        // Initialize views
        usernameField = findViewById(R.id.usernameField)
        budgetField = findViewById(R.id.passwordField) // in your layout, this is the budget field
        startButton = findViewById(R.id.startButton)

        // Make budget input numeric only
        budgetField.inputType = android.text.InputType.TYPE_CLASS_NUMBER or
                android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL

        startButton.setOnClickListener {
            val username = usernameField.text.toString().trim()
            val budgetText = budgetField.text.toString().trim()

            // Validate input
            if (username.isEmpty()) {
                Toast.makeText(this, "Please enter a username", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (budgetText.isEmpty()) {
                Toast.makeText(this, "Please enter a budget", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val budget = try {
                budgetText.toDouble()
            } catch (e: NumberFormatException) {
                Toast.makeText(this, "Please enter a valid number for budget", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (budget <= 0) {
                Toast.makeText(this, "Budget must be greater than zero", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Save username and budget in SharedPreferences
            val sharedPref = getSharedPreferences("userPrefs", Context.MODE_PRIVATE)
            with(sharedPref.edit()) {
                putString("username", username)
                putFloat("budget", budget.toFloat())
                apply()
            }

            Toast.makeText(this, "Saved successfully!", Toast.LENGTH_SHORT).show()

            // Navigate to MainActivity
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}