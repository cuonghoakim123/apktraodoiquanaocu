package com.app.clothexchange.utils

import android.content.Context
import android.widget.ImageView
import android.widget.Toast
import com.app.clothexchange.R
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.*

// Toast extensions
fun Context.showToast(message: String, duration: Int = Toast.LENGTH_SHORT) {
    Toast.makeText(this, message, duration).show()
}

// ImageView extensions
fun ImageView.loadImage(url: String?) {
    if (url.isNullOrEmpty()) {
        // Hiển thị placeholder mặc định
        this.setImageResource(R.drawable.ic_placeholder_image)
        return
    }
    
    val baseUrl = "http://10.0.2.2:3000"
    val fullUrl = if (url.startsWith("http")) url else "$baseUrl$url"
    
    Glide.with(this.context)
        .load(fullUrl)
        .placeholder(R.drawable.ic_placeholder_image)
        .error(R.drawable.ic_placeholder_image)
        .diskCacheStrategy(DiskCacheStrategy.ALL)
        .into(this)
}

// Format price
fun Double.formatPrice(): String {
    val format = NumberFormat.getCurrencyInstance(Locale("vi", "VN"))
    return format.format(this)
}

// Format date
fun String.formatDate(): String {
    return try {
        val parser = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault())
        parser.timeZone = TimeZone.getTimeZone("UTC")
        val date = parser.parse(this)
        
        val formatter = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
        date?.let { formatter.format(it) } ?: this
    } catch (e: Exception) {
        this
    }
}

// Get time ago
fun String.getTimeAgo(context: Context): String {
    return try {
        val parser = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault())
        parser.timeZone = TimeZone.getTimeZone("UTC")
        val date = parser.parse(this)
        
        val now = Date()
        val diff = now.time - (date?.time ?: 0)
        
        val seconds = diff / 1000
        val minutes = seconds / 60
        val hours = minutes / 60
        val days = hours / 24
        
        when {
            seconds < 60 -> "Vừa xong"
            minutes < 60 -> "$minutes phút trước"
            hours < 24 -> "$hours giờ trước"
            days < 7 -> "$days ngày trước"
            else -> this.formatDate()
        }
    } catch (e: Exception) {
        this
    }
}

// Simple time ago format (without context)
fun formatTimeAgo(dateString: String): String {
    return try {
        val parser = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault())
        parser.timeZone = TimeZone.getTimeZone("UTC")
        val date = parser.parse(dateString)
        
        val now = Date()
        val diff = now.time - (date?.time ?: 0)
        
        val seconds = diff / 1000
        val minutes = seconds / 60
        val hours = minutes / 60
        val days = hours / 24
        
        when {
            seconds < 60 -> "Vừa xong"
            minutes < 60 -> "${minutes}p"
            hours < 24 -> "${hours}h"
            days < 7 -> "${days}d"
            else -> {
                val formatter = SimpleDateFormat("dd/MM", Locale.getDefault())
                date?.let { formatter.format(it) } ?: dateString
            }
        }
    } catch (e: Exception) {
        dateString
    }
}


