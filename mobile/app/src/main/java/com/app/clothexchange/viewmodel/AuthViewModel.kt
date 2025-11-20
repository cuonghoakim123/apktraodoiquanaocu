package com.app.clothexchange.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.clothexchange.data.model.AuthResponse
import com.app.clothexchange.data.model.User
import com.app.clothexchange.data.repository.AuthRepository
import com.app.clothexchange.utils.Resource
import kotlinx.coroutines.launch
import java.io.File

class AuthViewModel : ViewModel() {

    private val repository = AuthRepository()

    private val _registerResult = MutableLiveData<Resource<AuthResponse>>()
    val registerResult: LiveData<Resource<AuthResponse>> = _registerResult

    private val _loginResult = MutableLiveData<Resource<AuthResponse>>()
    val loginResult: LiveData<Resource<AuthResponse>> = _loginResult

    private val _profileResult = MutableLiveData<Resource<User>>()
    val profileResult: LiveData<Resource<User>> = _profileResult

    private val _updateProfileResult = MutableLiveData<Resource<User>>()
    val updateProfileResult: LiveData<Resource<User>> = _updateProfileResult

    fun register(fullName: String, email: String?, phone: String?, password: String) {
        viewModelScope.launch {
            _registerResult.postValue(Resource.Loading())
            try {
                val response = repository.register(fullName, email, phone, password)
                if (response.isSuccessful && response.body()?.success == true) {
                    response.body()?.data?.let {
                        _registerResult.postValue(Resource.Success(it))
                    } ?: _registerResult.postValue(Resource.Error("Không có dữ liệu"))
                } else {
                    _registerResult.postValue(
                        Resource.Error(response.body()?.message ?: "Đăng ký thất bại")
                    )
                }
            } catch (e: Exception) {
                _registerResult.postValue(Resource.Error(e.message ?: "Lỗi kết nối"))
            }
        }
    }

    fun login(emailOrPhone: String, password: String) {
        viewModelScope.launch {
            _loginResult.postValue(Resource.Loading())
            try {
                val response = repository.login(emailOrPhone, password)
                if (response.isSuccessful && response.body()?.success == true) {
                    response.body()?.data?.let {
                        _loginResult.postValue(Resource.Success(it))
                    } ?: _loginResult.postValue(Resource.Error("Không có dữ liệu"))
                } else {
                    _loginResult.postValue(
                        Resource.Error(response.body()?.message ?: "Đăng nhập thất bại")
                    )
                }
            } catch (e: Exception) {
                _loginResult.postValue(Resource.Error(e.message ?: "Lỗi kết nối"))
            }
        }
    }

    fun getProfile() {
        viewModelScope.launch {
            _profileResult.postValue(Resource.Loading())
            try {
                val response = repository.getProfile()
                if (response.isSuccessful && response.body()?.success == true) {
                    response.body()?.data?.let {
                        _profileResult.postValue(Resource.Success(it))
                    } ?: _profileResult.postValue(Resource.Error("Không có dữ liệu"))
                } else {
                    _profileResult.postValue(
                        Resource.Error(response.body()?.message ?: "Không thể lấy thông tin profile")
                    )
                }
            } catch (e: Exception) {
                _profileResult.postValue(Resource.Error(e.message ?: "Lỗi kết nối"))
            }
        }
    }

    fun updateProfile(
        fullName: String?,
        email: String?,
        phone: String?,
        address: String?,
        bio: String?,
        avatarFile: File?
    ) {
        viewModelScope.launch {
            _updateProfileResult.postValue(Resource.Loading())
            try {
                android.util.Log.d("AuthViewModel", "Updating profile - avatarFile: ${avatarFile?.absolutePath}, size: ${avatarFile?.length()}")
                
                val response = repository.updateProfile(
                    fullName, email, phone, address, bio, avatarFile
                )
                
                android.util.Log.d("AuthViewModel", "Update profile response - code: ${response.code()}, isSuccessful: ${response.isSuccessful}")
                
                if (response.isSuccessful && response.body()?.success == true) {
                    response.body()?.data?.let {
                        android.util.Log.d("AuthViewModel", "Update profile successful")
                        _updateProfileResult.postValue(Resource.Success(it))
                    } ?: run {
                        android.util.Log.e("AuthViewModel", "Update profile success but no data")
                        _updateProfileResult.postValue(Resource.Error("Không có dữ liệu"))
                    }
                } else {
                    // Try to read error message
                    val responseCode = response.code()
                    val bodyMessage = response.body()?.message
                    val errorMessage = bodyMessage ?: "Cập nhật thất bại (HTTP $responseCode)"
                    
                    android.util.Log.e("AuthViewModel", "Update profile failed - code: $responseCode, message: $errorMessage")
                    _updateProfileResult.postValue(Resource.Error(errorMessage))
                }
            } catch (e: Exception) {
                android.util.Log.e("AuthViewModel", "Update profile exception: ${e.message}", e)
                e.printStackTrace()
                _updateProfileResult.postValue(Resource.Error(e.message ?: "Lỗi kết nối"))
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            repository.logout()
        }
    }
}











