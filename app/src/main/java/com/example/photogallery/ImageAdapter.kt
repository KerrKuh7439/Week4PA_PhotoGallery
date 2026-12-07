package com.example.photogallery

import android.content.Context
import android.view.View
import android.view.ViewGroup
import android.widget.AbsListView
import android.widget.BaseAdapter
import android.widget.ImageView

// Kerri Kuhnke
// Performance Assessment - Photo Gallery
// 6 December 2026

class ImageAdapter(
    private val context: Context,
    private val images: IntArray
) : BaseAdapter() {

    override fun getCount(): Int {
        return images.size
    }

    override fun getItem(position: Int): Any {
        return images[position]
    }

    override fun getItemId(position: Int): Long {
        return position.toLong()
    }

    override fun getView(
        position: Int,
        convertView: View?,
        parent: ViewGroup?
    ): View {

        val imageView = convertView as? ImageView
            ?: ImageView(context)

        val height = (150 *
                context.resources.displayMetrics.density).toInt()

        imageView.layoutParams = AbsListView.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            height
        )

        imageView.scaleType = ImageView.ScaleType.CENTER_CROP

        imageView.setImageResource(images[position])

        imageView.contentDescription =
            context.getString(R.string.vacation_photo) +
                    " ${position + 1}"

        return imageView
    }
}