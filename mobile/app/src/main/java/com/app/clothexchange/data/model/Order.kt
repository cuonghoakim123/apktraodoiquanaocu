package com.app.clothexchange.data.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Order(
    val id: Int,
    val buyer_id: Int,
    val seller_id: Int,
    val product_id: Int,
    val status: String, // pending, accepted, rejected, completed, cancelled
    val buyer_address: String?,
    val buyer_phone: String?,
    val notes: String?,
    val created_at: String,
    val updated_at: String,
    val product: Product?,
    val buyer: User?,
    val seller: User?
) : Parcelable

