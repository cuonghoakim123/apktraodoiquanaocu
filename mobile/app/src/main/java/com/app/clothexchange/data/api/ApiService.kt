package com.app.clothexchange.data.api

import com.app.clothexchange.data.model.*
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.*

interface ApiService {
    
    // Auth
    @POST("auth/register")
    suspend fun register(@Body body: Map<String, String>): Response<ApiResponse<AuthResponse>>
    
    @POST("auth/login")
    suspend fun login(@Body body: Map<String, String>): Response<ApiResponse<AuthResponse>>
    
    @GET("auth/profile")
    suspend fun getProfile(): Response<ApiResponse<User>>
    
    @Multipart
    @PUT("auth/profile")
    suspend fun updateProfile(
        @Part("full_name") fullName: RequestBody?,
        @Part("email") email: RequestBody?,
        @Part("phone") phone: RequestBody?,
        @Part("address") address: RequestBody?,
        @Part("bio") bio: RequestBody?,
        @Part avatar: MultipartBody.Part?
    ): Response<ApiResponse<User>>
    
    // Products
    @GET("products")
    suspend fun getProducts(
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 20,
        @Query("category_id") categoryId: Int? = null,
        @Query("min_price") minPrice: Double? = null,
        @Query("max_price") maxPrice: Double? = null,
        @Query("condition_status") conditionStatus: String? = null,
        @Query("size") size: String? = null,
        @Query("brand") brand: String? = null,
        @Query("search") search: String? = null,
        @Query("user_id") userId: Int? = null,
        @Query("status") status: String = "available"
    ): Response<PaginatedResponse<Product>>
    
    @GET("products/{id}")
    suspend fun getProductById(@Path("id") id: Int): Response<ApiResponse<Product>>
    
    @Multipart
    @POST("products")
    suspend fun createProduct(
        @Part("title") title: RequestBody,
        @Part("description") description: RequestBody?,
        @Part("price") price: RequestBody?,
        @Part("is_exchange") isExchange: RequestBody,
        @Part("condition_status") conditionStatus: RequestBody,
        @Part("size") size: RequestBody?,
        @Part("brand") brand: RequestBody?,
        @Part("color") color: RequestBody?,
        @Part("category_id") categoryId: RequestBody?,
        @Part images: List<MultipartBody.Part>?
    ): Response<ApiResponse<Product>>
    
    @Multipart
    @PUT("products/{id}")
    suspend fun updateProduct(
        @Path("id") id: Int,
        @Part("title") title: RequestBody,
        @Part("description") description: RequestBody?,
        @Part("price") price: RequestBody?,
        @Part("is_exchange") isExchange: RequestBody,
        @Part("condition_status") conditionStatus: RequestBody,
        @Part("size") size: RequestBody?,
        @Part("brand") brand: RequestBody?,
        @Part("color") color: RequestBody?,
        @Part("category_id") categoryId: RequestBody?,
        @Part images: List<MultipartBody.Part>?
    ): Response<ApiResponse<Product>>
    
    @DELETE("products/{id}")
    suspend fun deleteProduct(@Path("id") id: Int): Response<ApiResponse<Unit>>
    
    // Categories
    @GET("categories")
    suspend fun getCategories(): Response<ApiResponse<List<Category>>>
    
    // Comments
    @GET("api/products/{productId}/comments")
    suspend fun getComments(
        @Path("productId") productId: Int,
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 20
    ): Response<PaginatedResponse<Comment>>
    
    @POST("api/products/{productId}/comments")
    suspend fun createComment(
        @Path("productId") productId: Int,
        @Body body: CreateCommentRequest
    ): Response<ApiResponse<Comment>>
    
    @DELETE("api/comments/{id}")
    suspend fun deleteComment(@Path("id") id: Int): Response<ApiResponse<Unit>>
    
    // Favorites
    @GET("favorites")
    suspend fun getFavorites(
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 20
    ): Response<PaginatedResponse<Favorite>>
    
    @POST("favorites/{productId}")
    suspend fun addFavorite(@Path("productId") productId: Int): Response<ApiResponse<Unit>>
    
    @DELETE("favorites/{productId}")
    suspend fun removeFavorite(@Path("productId") productId: Int): Response<ApiResponse<Unit>>
    
    // Chats
    @GET("chats")
    suspend fun getConversations(): Response<ApiResponse<List<Conversation>>>
    
    @POST("chats")
    suspend fun createOrGetConversation(@Body body: Map<String, Int>): Response<ApiResponse<Conversation>>
    
    @GET("chats/{id}/messages")
    suspend fun getMessages(
        @Path("id") id: Int,
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 50
    ): Response<PaginatedResponse<Message>>
    
    @POST("chats/{id}/messages")
    suspend fun sendMessage(
        @Path("id") id: Int,
        @Body body: Map<String, String>
    ): Response<ApiResponse<Message>>
    
    // Orders
    @GET("orders")
    suspend fun getOrders(
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 20,
        @Query("status") status: String? = null
    ): Response<PaginatedResponse<Order>>
    
    @GET("orders/{id}")
    suspend fun getOrderById(@Path("id") id: Int): Response<ApiResponse<Order>>
    
    @POST("orders")
    suspend fun createOrder(@Body body: Map<String, Any>): Response<ApiResponse<Order>>
    
    @PUT("orders/{id}/status")
    suspend fun updateOrderStatus(
        @Path("id") id: Int,
        @Body body: Map<String, String>
    ): Response<ApiResponse<Order>>
}

data class Favorite(
    val id: Int,
    val user_id: Int,
    val product_id: Int,
    val created_at: String,
    val product: Product?
)




