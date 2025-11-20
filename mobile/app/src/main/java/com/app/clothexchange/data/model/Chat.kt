package com.app.clothexchange.data.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Conversation(
    val id: Int,
    val user1_id: Int,
    val user2_id: Int,
    val last_message: String?,
    val last_message_at: String,
    val created_at: String,
    val user1: User?,
    val user2: User?
) : Parcelable

@Parcelize
data class Message(
    val id: Int,
    val conversation_id: Int,
    val sender_id: Int,
    val content: String,
    val is_read: Boolean,
    val created_at: String,
    val sender: User?
) : Parcelable












