package com.app.clothexchange.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.clothexchange.data.api.Favorite
import com.app.clothexchange.data.repository.FavoriteRepository
import com.app.clothexchange.utils.Resource
import kotlinx.coroutines.launch

class FavoriteViewModel : ViewModel() {

    private val repository = FavoriteRepository()

    private val _favoritesResult = MutableLiveData<Resource<List<Favorite>>>()
    val favoritesResult: LiveData<Resource<List<Favorite>>> = _favoritesResult

    private val _addFavoriteResult = MutableLiveData<Resource<Unit>>()
    val addFavoriteResult: LiveData<Resource<Unit>> = _addFavoriteResult

    private val _removeFavoriteResult = MutableLiveData<Resource<Unit>>()
    val removeFavoriteResult: LiveData<Resource<Unit>> = _removeFavoriteResult

    fun getFavorites(page: Int = 1) {
        viewModelScope.launch {
            _favoritesResult.postValue(Resource.Loading())
            try {
                val response = repository.getFavorites(page)
                if (response.isSuccessful && response.body()?.success == true) {
                    response.body()?.data?.favorites?.let { favoritesList: List<Favorite> ->
                        _favoritesResult.postValue(Resource.Success(favoritesList))
                    } ?: _favoritesResult.postValue(Resource.Error("Không có dữ liệu"))
                } else {
                    val errorMsg = response.body()?.message ?: "Không thể tải danh sách yêu thích"
                    _favoritesResult.postValue(Resource.Error(errorMsg))
                }
            } catch (e: Exception) {
                _favoritesResult.postValue(Resource.Error(e.message ?: "Lỗi kết nối"))
            }
        }
    }

    fun addFavorite(productId: Int) {
        viewModelScope.launch {
            _addFavoriteResult.postValue(Resource.Loading())
            try {
                val response = repository.addFavorite(productId)
                if (response.isSuccessful && response.body()?.success == true) {
                    _addFavoriteResult.postValue(Resource.Success(Unit))
                } else {
                    val errorMsg = response.body()?.message ?: "Thêm yêu thích thất bại"
                    _addFavoriteResult.postValue(Resource.Error(errorMsg))
                }
            } catch (e: Exception) {
                _addFavoriteResult.postValue(Resource.Error(e.message ?: "Lỗi kết nối"))
            }
        }
    }

    fun removeFavorite(productId: Int) {
        viewModelScope.launch {
            _removeFavoriteResult.postValue(Resource.Loading())
            try {
                val response = repository.removeFavorite(productId)
                if (response.isSuccessful && response.body()?.success == true) {
                    _removeFavoriteResult.postValue(Resource.Success(Unit))
                } else {
                    val errorMsg = response.body()?.message ?: "Xóa yêu thích thất bại"
                    _removeFavoriteResult.postValue(Resource.Error(errorMsg))
                }
            } catch (e: Exception) {
                _removeFavoriteResult.postValue(Resource.Error(e.message ?: "Lỗi kết nối"))
            }
        }
    }
}
