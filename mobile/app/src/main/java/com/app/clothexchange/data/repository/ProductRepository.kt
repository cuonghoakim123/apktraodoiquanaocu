package com.app.clothexchange.data.repository

import com.app.clothexchange.data.api.ApiConfig
import com.app.clothexchange.data.model.*
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import retrofit2.Response
import java.io.File

class ProductRepository {

    private val apiService = ApiConfig.apiService

    suspend fun getProducts(
        page: Int = 1,
        limit: Int = 20,
        categoryId: Int? = null,
        minPrice: Double? = null,
        maxPrice: Double? = null,
        conditionStatus: String? = null,
        size: String? = null,
        brand: String? = null,
        search: String? = null,
        userId: Int? = null,
        status: String = "available"
    ): Response<PaginatedResponse<Product>> {
        return apiService.getProducts(
            page, limit, categoryId, minPrice, maxPrice,
            conditionStatus, size, brand, search, userId, status
        )
    }

    suspend fun getProductById(id: Int): Response<ApiResponse<Product>> {
        return apiService.getProductById(id)
    }

    suspend fun createProduct(
        title: String,
        description: String?,
        price: Double?,
        isExchange: Boolean,
        conditionStatus: String,
        size: String?,
        brand: String?,
        color: String?,
        categoryId: Int?,
        imageFiles: List<File>?
    ): Response<ApiResponse<Product>> {
        val titleBody = title.toRequestBody("text/plain".toMediaTypeOrNull())
        val descriptionBody = description?.toRequestBody("text/plain".toMediaTypeOrNull())
        val priceBody = price?.toString()?.toRequestBody("text/plain".toMediaTypeOrNull())
        val isExchangeBody = isExchange.toString().toRequestBody("text/plain".toMediaTypeOrNull())
        val conditionBody = conditionStatus.toRequestBody("text/plain".toMediaTypeOrNull())
        val sizeBody = size?.toRequestBody("text/plain".toMediaTypeOrNull())
        val brandBody = brand?.toRequestBody("text/plain".toMediaTypeOrNull())
        val colorBody = color?.toRequestBody("text/plain".toMediaTypeOrNull())
        val categoryBody = categoryId?.toString()?.toRequestBody("text/plain".toMediaTypeOrNull())

        val imageParts = imageFiles?.map { file ->
            // Detect proper MIME type based on file extension
            val mimeType = when (file.extension.lowercase()) {
                "jpg", "jpeg" -> "image/jpeg"
                "png" -> "image/png"
                "gif" -> "image/gif"
                "webp" -> "image/webp"
                else -> "image/jpeg" // Default fallback
            }
            val requestBody = file.asRequestBody(mimeType.toMediaTypeOrNull())
            MultipartBody.Part.createFormData("images", file.name, requestBody)
        }

        return apiService.createProduct(
            titleBody, descriptionBody, priceBody, isExchangeBody,
            conditionBody, sizeBody, brandBody, colorBody, categoryBody, imageParts
        )
    }

    suspend fun updateProduct(
        id: Int,
        title: String,
        description: String?,
        price: Double?,
        isExchange: Boolean,
        conditionStatus: String,
        size: String?,
        brand: String?,
        color: String?,
        categoryId: Int?,
        imageFiles: List<File>?
    ): Response<ApiResponse<Product>> {
        val titleBody = title.toRequestBody("text/plain".toMediaTypeOrNull())
        val descriptionBody = description?.toRequestBody("text/plain".toMediaTypeOrNull())
        val priceBody = price?.toString()?.toRequestBody("text/plain".toMediaTypeOrNull())
        val isExchangeBody = isExchange.toString().toRequestBody("text/plain".toMediaTypeOrNull())
        val conditionBody = conditionStatus.toRequestBody("text/plain".toMediaTypeOrNull())
        val sizeBody = size?.toRequestBody("text/plain".toMediaTypeOrNull())
        val brandBody = brand?.toRequestBody("text/plain".toMediaTypeOrNull())
        val colorBody = color?.toRequestBody("text/plain".toMediaTypeOrNull())
        val categoryBody = categoryId?.toString()?.toRequestBody("text/plain".toMediaTypeOrNull())

        val imageParts = imageFiles?.map { file ->
            // Detect proper MIME type based on file extension
            val mimeType = when (file.extension.lowercase()) {
                "jpg", "jpeg" -> "image/jpeg"
                "png" -> "image/png"
                "gif" -> "image/gif"
                "webp" -> "image/webp"
                else -> "image/jpeg" // Default fallback
            }
            val requestBody = file.asRequestBody(mimeType.toMediaTypeOrNull())
            MultipartBody.Part.createFormData("images", file.name, requestBody)
        }

        return apiService.updateProduct(
            id, titleBody, descriptionBody, priceBody, isExchangeBody,
            conditionBody, sizeBody, brandBody, colorBody, categoryBody, imageParts
        )
    }

    suspend fun deleteProduct(id: Int): Response<ApiResponse<Unit>> {
        return apiService.deleteProduct(id)
    }

    suspend fun getCategories(): Response<ApiResponse<List<Category>>> {
        return apiService.getCategories()
    }
}


