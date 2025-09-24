package com.sudh.ledger

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Check if it's the first launch
        val prefs = getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
        val isFirstLaunch = prefs.getBoolean("isFirstLaunch", true)

        if (isFirstLaunch) {
            setContentView(R.layout.activity_main) // your splash layout

            // Set first launch to false
            prefs.edit().putBoolean("isFirstLaunch", false).apply()

            // Wait 5 seconds, then go to next activity
            Handler(Looper.getMainLooper()).postDelayed({
                startActivity(Intent(this, LoginActivity::class.java)) // your next activity
                finish()
            }, 7000) // 5000ms = 5 seconds

        } else {
            // Skip splash, go directly to next activity
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}
