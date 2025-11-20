package com.app.clothexchange.data.repository

import com.app.clothexchange.data.api.ApiConfig
import com.app.clothexchange.data.model.ApiResponse
import com.app.clothexchange.data.model.Comment
import com.app.clothexchange.data.model.CreateCommentRequest
import com.app.clothexchange.data.model.PaginatedResponse
import retrofit2.Response

class CommentRepository {
    
    private val apiService = ApiConfig.apiService
    suspend fun getComments(
        productId: Int,
        page: Int = 1,
        limit: Int = 20
    ): Response<PaginatedResponse<Comment>> {
        return apiService.getComments(productId, page, limit)
    }

    suspend fun createComment(
        productId: Int,
        body: CreateCommentRequest
    ): Response<ApiResponse<Comment>> {
        return apiService.createComment(productId, body)
    }

    suspend fun deleteComment(commentId: Int): Response<ApiResponse<Unit>> {
        return apiService.deleteComment(commentId)
    }
}