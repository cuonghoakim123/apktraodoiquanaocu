package com.app.clothexchange.data.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\"\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0006\u0010\t\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u000bJ.\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u00062\b\b\u0002\u0010\u000f\u001a\u00020\n2\b\b\u0002\u0010\u0010\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u0011J\"\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0006\u0010\t\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2 = {"Lcom/app/clothexchange/data/repository/FavoriteRepository;", "", "()V", "apiService", "Lcom/app/clothexchange/data/api/ApiService;", "addFavorite", "Lretrofit2/Response;", "Lcom/app/clothexchange/data/model/ApiResponse;", "", "productId", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFavorites", "Lcom/app/clothexchange/data/model/PaginatedResponse;", "Lcom/app/clothexchange/data/api/Favorite;", "page", "limit", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeFavorite", "app_debug"})
public final class FavoriteRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.app.clothexchange.data.api.ApiService apiService = null;
    
    public FavoriteRepository() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getFavorites(int page, int limit, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.app.clothexchange.data.model.PaginatedResponse<com.app.clothexchange.data.api.Favorite>>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object addFavorite(int productId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.app.clothexchange.data.model.ApiResponse<kotlin.Unit>>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object removeFavorite(int productId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.app.clothexchange.data.model.ApiResponse<kotlin.Unit>>> $completion) {
        return null;
    }
}