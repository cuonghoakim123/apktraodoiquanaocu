package com.app.clothexchange.data.repository

import com.app.clothexchange.ClothExchangeApp
import com.app.clothexchange.data.api.ApiConfig
import com.app.clothexchange.data.model.ApiResponse
import com.app.clothexchange.data.model.AuthResponse
import com.app.clothexchange.data.model.User
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import retrofit2.Response
import java.io.File

class AuthRepository {

    private val apiService = ApiConfig.apiService
    private val prefsManager = ClothExchangeApp.instance.preferencesManager

    suspend fun register(
        fullName: String,
        email: String?,
        phone: String?,
        password: String
    ): Response<ApiResponse<AuthResponse>> {
        val body = mutableMapOf(
            "full_name" to fullName,
            "password" to password
        )
        if (!email.isNullOrEmpty()) body["email"] = email
        if (!phone.isNullOrEmpty()) body["phone"] = phone

        val response = apiService.register(body)

        if (response.isSuccessful && response.body()?.success == true) {
            response.body()?.data?.let { authResponse ->
                prefsManager.saveAuthToken(authResponse.token)
                prefsManager.saveUserId(authResponse.user.id.toString())
            }
        }

        return response
    }

    suspend fun login(
        emailOrPhone: String,
        password: String
    ): Response<ApiResponse<AuthResponse>> {
        val body = mapOf(
            "email_or_phone" to emailOrPhone,
            "password" to password
        )

        val response = apiService.login(body)

        if (response.isSuccessful && response.body()?.success == true) {
            response.body()?.data?.let { authResponse ->
                prefsManager.saveAuthToken(authResponse.token)
                prefsManager.saveUserId(authResponse.user.id.toString())
            }
        }

        return response
    }

    suspend fun getProfile(): Response<ApiResponse<User>> {
        return apiService.getProfile()
    }

    suspend fun updateProfile(
        fullName: String?,
        email: String?,
        phone: String?,
        address: String?,
        bio: String?,
        avatarFile: File?
    ): Response<ApiResponse<User>> {
        val fullNameBody = fullName?.toRequestBody("text/plain".toMediaTypeOrNull())
        val emailBody = email?.toRequestBody("text/plain".toMediaTypeOrNull())
        val phoneBody = phone?.toRequestBody("text/plain".toMediaTypeOrNull())
        val addressBody = address?.toRequestBody("text/plain".toMediaTypeOrNull())
        val bioBody = bio?.toRequestBody("text/plain".toMediaTypeOrNull())

        val avatarPart = avatarFile?.let { file ->
            android.util.Log.d("AuthRepository", "Processing avatar file: ${file.absolutePath}")
            android.util.Log.d("AuthRepository", "File exists: ${file.exists()}, size: ${file.length()} bytes")
            
            if (!file.exists() || file.length() == 0L) {
                android.util.Log.e("AuthRepository", "Avatar file does not exist or is empty")
                null
            } else {
                val requestBody = file.asRequestBody("image/jpeg".toMediaTypeOrNull())
                val fileName = file.name
                android.util.Log.d("AuthRepository", "Creating multipart for avatar: $fileName")
                MultipartBody.Part.createFormData("avatar", fileName, requestBody)
            }
        }
        
        android.util.Log.d("AuthRepository", "Update profile request - avatarPart: ${avatarPart != null}")

        return apiService.updateProfile(
            fullNameBody, emailBody, phoneBody, addressBody, bioBody, avatarPart
        )
    }

    suspend fun logout() {
        prefsManager.clearAuth()
    }
}











