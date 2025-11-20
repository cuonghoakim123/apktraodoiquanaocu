package com.app.clothexchange.data.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class User(
    val id: Int,
    val full_name: String,
    val email: String?,
    val phone: String?,
    val avatar_url: String?,
    val address: String?,
    val bio: String?,
    val is_verified: Boolean,
    val created_at: String,
    val updated_at: String
) : Parcelable












