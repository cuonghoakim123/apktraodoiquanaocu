package com.app.clothexchange.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u0018\u001a\u00020\u00062\b\b\u0002\u0010\u0019\u001a\u00020\u0017J\u000e\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0017R\u001a\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR#\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00050\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u001d\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2 = {"Lcom/app/clothexchange/viewmodel/FavoriteViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "_addFavoriteResult", "Landroidx/lifecycle/MutableLiveData;", "Lcom/app/clothexchange/utils/Resource;", "", "_favoritesResult", "", "Lcom/app/clothexchange/data/api/Favorite;", "_removeFavoriteResult", "addFavoriteResult", "Landroidx/lifecycle/LiveData;", "getAddFavoriteResult", "()Landroidx/lifecycle/LiveData;", "favoritesResult", "getFavoritesResult", "removeFavoriteResult", "getRemoveFavoriteResult", "repository", "Lcom/app/clothexchange/data/repository/FavoriteRepository;", "addFavorite", "productId", "", "getFavorites", "page", "removeFavorite", "app_debug"})
public final class FavoriteViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.app.clothexchange.data.repository.FavoriteRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.app.clothexchange.utils.Resource<java.util.List<com.app.clothexchange.data.api.Favorite>>> _favoritesResult = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.app.clothexchange.utils.Resource<java.util.List<com.app.clothexchange.data.api.Favorite>>> favoritesResult = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.app.clothexchange.utils.Resource<kotlin.Unit>> _addFavoriteResult = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.app.clothexchange.utils.Resource<kotlin.Unit>> addFavoriteResult = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.app.clothexchange.utils.Resource<kotlin.Unit>> _removeFavoriteResult = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.app.clothexchange.utils.Resource<kotlin.Unit>> removeFavoriteResult = null;
    
    public FavoriteViewModel() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.app.clothexchange.utils.Resource<java.util.List<com.app.clothexchange.data.api.Favorite>>> getFavoritesResult() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.app.clothexchange.utils.Resource<kotlin.Unit>> getAddFavoriteResult() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.app.clothexchange.utils.Resource<kotlin.Unit>> getRemoveFavoriteResult() {
        return null;
    }
    
    public final void getFavorites(int page) {
    }
    
    public final void addFavorite(int productId) {
    }
    
    public final void removeFavorite(int productId) {
    }
}