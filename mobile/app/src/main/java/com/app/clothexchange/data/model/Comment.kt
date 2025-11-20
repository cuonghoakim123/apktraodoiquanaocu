package com.app.clothexchange.data.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Comment(
    val id: Int,
    val product_id: Int,
    val user_id: Int,
    val content: String,
    val parent_id: Int?,
    val created_at: String,
    val updated_at: String,
    val user: User?,
    val replies: List<Comment>?
) : Parcelable












