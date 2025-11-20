package com.app.clothexchange.data.repository

import com.app.clothexchange.data.api.ApiConfig
import com.app.clothexchange.data.model.ApiResponse
import com.app.clothexchange.data.model.Order
import com.app.clothexchange.data.model.PaginatedResponse
import retrofit2.Response

class OrderRepository {

    private val apiService = ApiConfig.apiService

    suspend fun getOrders(page: Int = 1, limit: Int = 20, status: String? = null): Response<PaginatedResponse<Order>> {
        return apiService.getOrders(page, limit, status)
    }

    suspend fun getOrderById(id: Int): Response<ApiResponse<Order>> {
        return apiService.getOrderById(id)
    }

    suspend fun createOrder(
        productId: Int,
        buyerAddress: String?,
        buyerPhone: String?,
        notes: String?
    ): Response<ApiResponse<Order>> {
        val body = mutableMapOf<String, Any>(
            "product_id" to productId
        )
        buyerAddress?.let { body["buyer_address"] = it }
        buyerPhone?.let { body["buyer_phone"] = it }
        notes?.let { body["notes"] = it }
        
        return apiService.createOrder(body)
    }

    suspend fun updateOrderStatus(id: Int, status: String): Response<ApiResponse<Order>> {
        return apiService.updateOrderStatus(id, mapOf("status" to status))
    }
}

