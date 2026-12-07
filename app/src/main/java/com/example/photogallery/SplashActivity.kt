package com.example.photogallery

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Handler
import android.os.Looper

// Kerri Kuhnke
// Performance Assessment - Photo Gallery
// 6 December 2026

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        // Hide the action bar on the splash screen
        supportActionBar?.hide()

        // Display the splash screen for three seconds
        Handler(Looper.getMainLooper()).postDelayed({

            // Launch the main gallery activity
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)

            // Close the splash screen
            finish()

        }, 3000)
    }
}