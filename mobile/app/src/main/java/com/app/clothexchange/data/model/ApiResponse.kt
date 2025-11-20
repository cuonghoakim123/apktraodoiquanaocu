package com.app.clothexchange.data.model

data class ApiResponse<T>(
    val success: Boolean,
    val message: String?,
    val data: T?
)

data class PaginatedResponse<T>(
    val success: Boolean,
    val message: String?,
    val data: PaginatedData<T>?
)

data class PaginatedData<T>(
    val products: List<T>?,
    val comments: List<T>?,
    val favorites: List<T>?,
    val messages: List<T>?,
    val orders: List<T>?,
    val data: List<T>?, // Generic fallback
    val pagination: Pagination
)

data class Pagination(
    val total: Int,
    val page: Int,
    val limit: Int,
    val totalPages: Int
)

data class AuthResponse(
    val user: User,
    val token: String
)


