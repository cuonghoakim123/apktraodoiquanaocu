package com.app.clothexchange.data.model

data class CreateCommentRequest(
    val content: String,
    val parent_id: Int? = null
)

