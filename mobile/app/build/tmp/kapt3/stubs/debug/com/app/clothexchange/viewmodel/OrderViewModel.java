package com.app.clothexchange.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J,\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001cJ\u000e\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001aJ&\u0010!\u001a\u00020\u00182\b\b\u0002\u0010\"\u001a\u00020\u001a2\b\b\u0002\u0010#\u001a\u00020\u001a2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u001cJ\u0016\u0010%\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001a2\u0006\u0010$\u001a\u00020\u001cR\u001a\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\t0\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR#\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\t0\u00050\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e\u00a8\u0006&"}, d2 = {"Lcom/app/clothexchange/viewmodel/OrderViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "_createOrderResult", "Landroidx/lifecycle/MutableLiveData;", "Lcom/app/clothexchange/utils/Resource;", "Lcom/app/clothexchange/data/model/Order;", "_orderDetailResult", "_ordersResult", "", "_updateOrderStatusResult", "createOrderResult", "Landroidx/lifecycle/LiveData;", "getCreateOrderResult", "()Landroidx/lifecycle/LiveData;", "orderDetailResult", "getOrderDetailResult", "ordersResult", "getOrdersResult", "repository", "Lcom/app/clothexchange/data/repository/OrderRepository;", "updateOrderStatusResult", "getUpdateOrderStatusResult", "createOrder", "", "productId", "", "buyerAddress", "", "buyerPhone", "notes", "getOrderById", "id", "getOrders", "page", "limit", "status", "updateOrderStatus", "app_debug"})
public final class OrderViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.app.clothexchange.data.repository.OrderRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.app.clothexchange.utils.Resource<java.util.List<com.app.clothexchange.data.model.Order>>> _ordersResult = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.app.clothexchange.utils.Resource<java.util.List<com.app.clothexchange.data.model.Order>>> ordersResult = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.app.clothexchange.utils.Resource<com.app.clothexchange.data.model.Order>> _orderDetailResult = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.app.clothexchange.utils.Resource<com.app.clothexchange.data.model.Order>> orderDetailResult = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.app.clothexchange.utils.Resource<com.app.clothexchange.data.model.Order>> _createOrderResult = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.app.clothexchange.utils.Resource<com.app.clothexchange.data.model.Order>> createOrderResult = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.app.clothexchange.utils.Resource<com.app.clothexchange.data.model.Order>> _updateOrderStatusResult = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.app.clothexchange.utils.Resource<com.app.clothexchange.data.model.Order>> updateOrderStatusResult = null;
    
    public OrderViewModel() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.app.clothexchange.utils.Resource<java.util.List<com.app.clothexchange.data.model.Order>>> getOrdersResult() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.app.clothexchange.utils.Resource<com.app.clothexchange.data.model.Order>> getOrderDetailResult() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.app.clothexchange.utils.Resource<com.app.clothexchange.data.model.Order>> getCreateOrderResult() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.app.clothexchange.utils.Resource<com.app.clothexchange.data.model.Order>> getUpdateOrderStatusResult() {
        return null;
    }
    
    public final void getOrders(int page, int limit, @org.jetbrains.annotations.Nullable()
    java.lang.String status) {
    }
    
    public final void getOrderById(int id) {
    }
    
    public final void createOrder(int productId, @org.jetbrains.annotations.Nullable()
    java.lang.String buyerAddress, @org.jetbrains.annotations.Nullable()
    java.lang.String buyerPhone, @org.jetbrains.annotations.Nullable()
    java.lang.String notes) {
    }
    
    public final void updateOrderStatus(int id, @org.jetbrains.annotations.NotNull()
    java.lang.String status) {
    }
}