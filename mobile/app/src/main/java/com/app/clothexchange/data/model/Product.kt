package com.app.clothexchange.data.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Product(
    val id: Int,
    val user_id: Int,
    val category_id: Int?,
    val title: String,
    val description: String?,
    val price: Double?,
    val is_exchange: Boolean,
    val condition_status: String,
    val size: String?,
    val brand: String?,
    val color: String?,
    val status: String,
    val view_count: Int,
    val created_at: String,
    val updated_at: String,
    val user: User?,
    val category: Category?,
    val images: List<ProductImage>?
) : Parcelable

@Parcelize
data class ProductImage(
    val id: Int,
    val product_id: Int,
    val image_url: String,
    val is_primary: Boolean,
    val created_at: String
) : Parcelable

@Parcelize
data class Category(
    val id: Int,
    val name: String,
    val description: String?,
    val icon_url: String?
) : Parcelable












