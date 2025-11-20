package com.app.clothexchange.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.clothexchange.data.model.Category
import com.app.clothexchange.data.model.Product
import com.app.clothexchange.data.repository.ProductRepository
import com.app.clothexchange.utils.Resource
import kotlinx.coroutines.launch
import java.io.File

class ProductViewModel : ViewModel() {

    private val repository = ProductRepository()

    private val _productsResult = MutableLiveData<Resource<List<Product>>>()
    val productsResult: LiveData<Resource<List<Product>>> = _productsResult

    private val _productDetailResult = MutableLiveData<Resource<Product>>()
    val productDetailResult: LiveData<Resource<Product>> = _productDetailResult

    private val _createProductResult = MutableLiveData<Resource<Product>>()
    val createProductResult: LiveData<Resource<Product>> = _createProductResult

    private val _categoriesResult = MutableLiveData<Resource<List<Category>>>()
    val categoriesResult: LiveData<Resource<List<Category>>> = _categoriesResult

    fun getProducts(
        page: Int = 1,
        categoryId: Int? = null,
        minPrice: Double? = null,
        maxPrice: Double? = null,
        conditionStatus: String? = null,
        search: String? = null,
        userId: Int? = null,
        status: String = "available"
    ) {
        viewModelScope.launch {
            _productsResult.postValue(Resource.Loading())
            try {
                val response = repository.getProducts(
                    page = page,
                    categoryId = categoryId,
                    minPrice = minPrice,
                    maxPrice = maxPrice,
                    conditionStatus = conditionStatus,
                    search = search,
                    userId = userId,
                    status = status
                )
                if (response.isSuccessful && response.body()?.success == true) {
                    val products = response.body()?.data?.products ?: emptyList()
                    _productsResult.postValue(Resource.Success(products))
                } else {
                    _productsResult.postValue(
                        Resource.Error(response.body()?.toString() ?: "Không thể tải sản phẩm")
                    )
                }
            } catch (e: Exception) {
                _productsResult.postValue(Resource.Error(e.message ?: "Lỗi kết nối"))
            }
        }
    }

    fun getProductById(id: Int) {
        viewModelScope.launch {
            _productDetailResult.postValue(Resource.Loading())
            try {
                val response = repository.getProductById(id)
                if (response.isSuccessful && response.body()?.success == true) {
                    response.body()?.data?.let {
                        _productDetailResult.postValue(Resource.Success(it))
                    } ?: _productDetailResult.postValue(Resource.Error("Không có dữ liệu"))
                } else {
                    _productDetailResult.postValue(
                        Resource.Error(response.body()?.message ?: "Không thể tải sản phẩm")
                    )
                }
            } catch (e: Exception) {
                _productDetailResult.postValue(Resource.Error(e.message ?: "Lỗi kết nối"))
            }
        }
    }

    fun createProduct(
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
    ) {
        viewModelScope.launch {
            _createProductResult.postValue(Resource.Loading())
            try {
                android.util.Log.d("ProductViewModel", "Creating product: title=$title, images=${imageFiles?.size ?: 0}")
                val response = repository.createProduct(
                    title, description, price, isExchange,
                    conditionStatus, size, brand, color, categoryId, imageFiles
                )
                android.util.Log.d("ProductViewModel", "Response code: ${response.code()}, success: ${response.body()?.success}")
                if (response.isSuccessful && response.body()?.success == true) {
                    response.body()?.data?.let {
                        _createProductResult.postValue(Resource.Success(it))
                    } ?: _createProductResult.postValue(Resource.Error("Không có dữ liệu"))
                } else {
                    val errorMsg = response.body()?.message ?: response.errorBody()?.string() ?: "Tạo sản phẩm thất bại"
                    android.util.Log.e("ProductViewModel", "Error: $errorMsg")
                    _createProductResult.postValue(Resource.Error(errorMsg))
                }
            } catch (e: Exception) {
                android.util.Log.e("ProductViewModel", "Exception: ${e.message}", e)
                _createProductResult.postValue(Resource.Error(e.message ?: "Lỗi kết nối"))
            }
        }
    }

    fun getCategories() {
        viewModelScope.launch {
            _categoriesResult.postValue(Resource.Loading())
            try {
                val response = repository.getCategories()
                if (response.isSuccessful && response.body()?.success == true) {
                    response.body()?.data?.let {
                        _categoriesResult.postValue(Resource.Success(it))
                    } ?: _categoriesResult.postValue(Resource.Error("Không có dữ liệu"))
                } else {
                    _categoriesResult.postValue(
                        Resource.Error(response.body()?.message ?: "Không thể tải danh mục")
                    )
                }
            } catch (e: Exception) {
                _categoriesResult.postValue(Resource.Error(e.message ?: "Lỗi kết nối"))
            }
        }
    }

    private val _updateProductResult = MutableLiveData<Resource<Product>>()
    val updateProductResult: LiveData<Resource<Product>> = _updateProductResult

    fun updateProduct(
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
    ) {
        viewModelScope.launch {
            _updateProductResult.postValue(Resource.Loading())
            try {
                android.util.Log.d("ProductViewModel", "Updating product: id=$id, title=$title")
                val response = repository.updateProduct(
                    id, title, description, price, isExchange,
                    conditionStatus, size, brand, color, categoryId, imageFiles
                )
                android.util.Log.d("ProductViewModel", "Update response code: ${response.code()}")
                if (response.isSuccessful && response.body()?.success == true) {
                    response.body()?.data?.let {
                        _updateProductResult.postValue(Resource.Success(it))
                    } ?: _updateProductResult.postValue(Resource.Error("Không có dữ liệu"))
                } else {
                    val errorMsg = response.body()?.message ?: response.errorBody()?.string() ?: "Cập nhật sản phẩm thất bại"
                    android.util.Log.e("ProductViewModel", "Error: $errorMsg")
                    _updateProductResult.postValue(Resource.Error(errorMsg))
                }
            } catch (e: Exception) {
                android.util.Log.e("ProductViewModel", "Exception: ${e.message}", e)
                _updateProductResult.postValue(Resource.Error(e.message ?: "Lỗi kết nối"))
            }
        }
    }

    private val _deleteProductResult = MutableLiveData<Resource<Unit>>()
    val deleteProductResult: LiveData<Resource<Unit>> = _deleteProductResult

    fun deleteProduct(id: Int) {
        viewModelScope.launch {
            _deleteProductResult.postValue(Resource.Loading())
            try {
                android.util.Log.d("ProductViewModel", "Deleting product: id=$id")
                val response = repository.deleteProduct(id)
                android.util.Log.d("ProductViewModel", "Delete response code: ${response.code()}")
                if (response.isSuccessful && response.body()?.success == true) {
                    _deleteProductResult.postValue(Resource.Success(Unit))
                } else {
                    val errorMsg = response.body()?.message ?: response.errorBody()?.string() ?: "Xóa sản phẩm thất bại"
                    android.util.Log.e("ProductViewModel", "Error: $errorMsg")
                    _deleteProductResult.postValue(Resource.Error(errorMsg))
                }
            } catch (e: Exception) {
                android.util.Log.e("ProductViewModel", "Exception: ${e.message}", e)
                _deleteProductResult.postValue(Resource.Error(e.message ?: "Lỗi kết nối"))
            }
        }
    }
}




