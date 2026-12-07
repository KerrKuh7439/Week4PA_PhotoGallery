package com.example.photogallery

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.GridView

// Kerri Kuhnke
// Performance Assessment - Photo Gallery
// 6 December 2026

class MainActivity : AppCompatActivity() {

    private val images = intArrayOf(
        R.drawable.photo1,
        R.drawable.photo2,
        R.drawable.photo3,
        R.drawable.photo4,
        R.drawable.photo5,
        R.drawable.photo6
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Display title and icon in the action bar
        supportActionBar?.title = getString(R.string.app_name)
        supportActionBar?.setDisplayShowHomeEnabled(true)
        supportActionBar?.setDisplayUseLogoEnabled(true)
        supportActionBar?.setLogo(R.mipmap.ic_launcher)

        // Connect the GridView to the image adapter
        val gridPhotos = findViewById<GridView>(R.id.gridPhotos)

        gridPhotos.adapter = ImageAdapter(this, images)

        // Open the selected photo
        gridPhotos.setOnItemClickListener { _, _, position, _ ->

            val intent = Intent(this, PhotoActivity::class.java)

            intent.putExtra("selectedImage", images[position])

            startActivity(intent)
        }
    }
}