package com.example.photogallery

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView

// Kerri Kuhnke
// Performance Assessment - Photo Gallery
// 6 December 2026

class PhotoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_photo)

        // Set the action bar title
        supportActionBar?.title = getString(R.string.photo_view)

        // Connect the layout components
        val imgSelectedPhoto =
            findViewById<ImageView>(R.id.imgSelectedPhoto)

        val btnBackToGallery =
            findViewById<Button>(R.id.btnBackToGallery)

        // Retrieve the selected image
        val selectedImage =
            intent.getIntExtra("selectedImage", 0)

        // Display the selected image
        if (selectedImage != 0) {
            imgSelectedPhoto.setImageResource(selectedImage)
        }

        // Return to the main gallery
        btnBackToGallery.setOnClickListener {
            finish()
        }
    }
}