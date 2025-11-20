package com.app.clothexchange.data.repository

import com.app.clothexchange.data.api.ApiConfig
import com.app.clothexchange.data.model.*
import com.app.clothexchange.data.api.Favorite
import retrofit2.Response

class FavoriteRepository {

    private val apiService = ApiConfig.apiService

    suspend fun getFavorites(
        page: Int = 1,
        limit: Int = 20
    ): Response<PaginatedResponse<Favorite>> {
        return apiService.getFavorites(page, limit)
    }

    suspend fun addFavorite(productId: Int): Response<ApiResponse<Unit>> {
        return apiService.addFavorite(productId)
    }

    suspend fun removeFavorite(productId: Int): Response<ApiResponse<Unit>> {
        return apiService.removeFavorite(productId)
    }
}