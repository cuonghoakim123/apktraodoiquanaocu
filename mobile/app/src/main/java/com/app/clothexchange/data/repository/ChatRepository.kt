package com.app.clothexchange.data.repository

import com.app.clothexchange.data.api.ApiConfig
import com.app.clothexchange.data.model.*
import retrofit2.Response

class ChatRepository {

    private val apiService = ApiConfig.apiService

    suspend fun getConversations(): Response<ApiResponse<List<Conversation>>> {
        return apiService.getConversations()
    }

    suspend fun createOrGetConversation(otherUserId: Int): Response<ApiResponse<Conversation>> {
        return apiService.createOrGetConversation(mapOf("other_user_id" to otherUserId))
    }

    suspend fun getMessages(
        conversationId: Int,
        page: Int = 1,
        limit: Int = 50
    ): Response<PaginatedResponse<Message>> {
        return apiService.getMessages(conversationId, page, limit)
    }

    suspend fun sendMessage(
        conversationId: Int,
        content: String
    ): Response<ApiResponse<Message>> {
        return apiService.sendMessage(conversationId, mapOf("content" to content))
    }
}












