package com.app.clothexchange.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.clothexchange.data.model.Order
import com.app.clothexchange.data.repository.OrderRepository
import com.app.clothexchange.utils.Resource
import kotlinx.coroutines.launch

class OrderViewModel : ViewModel() {

    private val repository = OrderRepository()

    private val _ordersResult = MutableLiveData<Resource<List<Order>>>()
    val ordersResult: LiveData<Resource<List<Order>>> = _ordersResult

    private val _orderDetailResult = MutableLiveData<Resource<Order>>()
    val orderDetailResult: LiveData<Resource<Order>> = _orderDetailResult

    private val _createOrderResult = MutableLiveData<Resource<Order>>()
    val createOrderResult: LiveData<Resource<Order>> = _createOrderResult

    private val _updateOrderStatusResult = MutableLiveData<Resource<Order>>()
    val updateOrderStatusResult: LiveData<Resource<Order>> = _updateOrderStatusResult

    fun getOrders(page: Int = 1, limit: Int = 20, status: String? = null) {
        viewModelScope.launch {
            _ordersResult.postValue(Resource.Loading())
            try {
                val response = repository.getOrders(page, limit, status)
                if (response.isSuccessful && response.body()?.success == true) {
                    val paginatedData = response.body()?.data
                    val orders = paginatedData?.orders ?: paginatedData?.data
                    if (orders != null && orders.isNotEmpty()) {
                        _ordersResult.postValue(Resource.Success(orders))
                    } else {
                        _ordersResult.postValue(Resource.Success(emptyList()))
                    }
                } else {
                    val errorMsg = response.body()?.message ?: "Không thể tải đơn hàng"
                    _ordersResult.postValue(Resource.Error(errorMsg))
                }
            } catch (e: Exception) {
                _ordersResult.postValue(Resource.Error(e.message ?: "Lỗi kết nối"))
            }
        }
    }

    fun getOrderById(id: Int) {
        viewModelScope.launch {
            _orderDetailResult.postValue(Resource.Loading())
            try {
                val response = repository.getOrderById(id)
                if (response.isSuccessful && response.body()?.success == true) {
                    response.body()?.data?.let {
                        _orderDetailResult.postValue(Resource.Success(it))
                    } ?: _orderDetailResult.postValue(Resource.Error("Không có dữ liệu"))
                } else {
                    val errorMsg = response.body()?.message ?: "Không thể tải đơn hàng"
                    _orderDetailResult.postValue(Resource.Error(errorMsg))
                }
            } catch (e: Exception) {
                _orderDetailResult.postValue(Resource.Error(e.message ?: "Lỗi kết nối"))
            }
        }
    }

    fun createOrder(
        productId: Int,
        buyerAddress: String?,
        buyerPhone: String?,
        notes: String?
    ) {
        viewModelScope.launch {
            _createOrderResult.postValue(Resource.Loading())
            try {
                val response = repository.createOrder(productId, buyerAddress, buyerPhone, notes)
                if (response.isSuccessful && response.body()?.success == true) {
                    response.body()?.data?.let {
                        _createOrderResult.postValue(Resource.Success(it))
                    } ?: _createOrderResult.postValue(Resource.Error("Không có dữ liệu"))
                } else {
                    val errorMsg = response.body()?.message ?: "Tạo đơn hàng thất bại"
                    _createOrderResult.postValue(Resource.Error(errorMsg))
                }
            } catch (e: Exception) {
                _createOrderResult.postValue(Resource.Error(e.message ?: "Lỗi kết nối"))
            }
        }
    }

    fun updateOrderStatus(id: Int, status: String) {
        viewModelScope.launch {
            _updateOrderStatusResult.postValue(Resource.Loading())
            try {
                val response = repository.updateOrderStatus(id, status)
                if (response.isSuccessful && response.body()?.success == true) {
                    response.body()?.data?.let {
                        _updateOrderStatusResult.postValue(Resource.Success(it))
                    } ?: _updateOrderStatusResult.postValue(Resource.Error("Không có dữ liệu"))
                } else {
                    val errorMsg = response.body()?.message ?: "Cập nhật trạng thái thất bại"
                    _updateOrderStatusResult.postValue(Resource.Error(errorMsg))
                }
            } catch (e: Exception) {
                _updateOrderStatusResult.postValue(Resource.Error(e.message ?: "Lỗi kết nối"))
            }
        }
    }
}

