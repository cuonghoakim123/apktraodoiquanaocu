package com.app.clothexchange.ui.main.fragments;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u001cH\u0002J$\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\b\u0010&\u001a\u00020\u001cH\u0016J\b\u0010\'\u001a\u00020\u001cH\u0016J\u001a\u0010(\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\u001f2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\b\u0010*\u001a\u00020\u001cH\u0002J\b\u0010+\u001a\u00020\u001cH\u0002J\b\u0010,\u001a\u00020\u001cH\u0002J\b\u0010-\u001a\u00020\u001cH\u0002J\u0017\u0010.\u001a\u00020\u001c2\b\u0010/\u001a\u0004\u0018\u00010\u000eH\u0002\u00a2\u0006\u0002\u00100R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u00048BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082.\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u000eX\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010\u001a\u00a8\u00061"}, d2 = {"Lcom/app/clothexchange/ui/main/fragments/HomeFragment;", "Landroidx/fragment/app/Fragment;", "()V", "_binding", "Lcom/app/clothexchange/databinding/FragmentHomeBinding;", "binding", "getBinding", "()Lcom/app/clothexchange/databinding/FragmentHomeBinding;", "categoryFilterAdapter", "Lcom/app/clothexchange/ui/adapter/CategoryFilterAdapter;", "currentProducts", "", "Lcom/app/clothexchange/data/model/Product;", "currentUserId", "", "productGridAdapter", "Lcom/app/clothexchange/ui/adapter/ProductGridAdapter;", "productViewModel", "Lcom/app/clothexchange/viewmodel/ProductViewModel;", "getProductViewModel", "()Lcom/app/clothexchange/viewmodel/ProductViewModel;", "productViewModel$delegate", "Lkotlin/Lazy;", "searchQuery", "", "selectedCategoryId", "Ljava/lang/Integer;", "filterProducts", "", "loadCurrentUserId", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "onResume", "onViewCreated", "view", "setupCategoryFilters", "setupListeners", "setupObservers", "setupRecyclerView", "updateCategorySelection", "selectedId", "(Ljava/lang/Integer;)V", "app_debug"})
public final class HomeFragment extends androidx.fragment.app.Fragment {
    @org.jetbrains.annotations.Nullable()
    private com.app.clothexchange.databinding.FragmentHomeBinding _binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy productViewModel$delegate = null;
    private com.app.clothexchange.ui.adapter.ProductGridAdapter productGridAdapter;
    private com.app.clothexchange.ui.adapter.CategoryFilterAdapter categoryFilterAdapter;
    private int currentUserId = 0;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.app.clothexchange.data.model.Product> currentProducts = null;
    @org.jetbrains.annotations.Nullable()
    private java.lang.Integer selectedCategoryId;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String searchQuery = "";
    
    public HomeFragment() {
        super();
    }
    
    private final com.app.clothexchange.databinding.FragmentHomeBinding getBinding() {
        return null;
    }
    
    private final com.app.clothexchange.viewmodel.ProductViewModel getProductViewModel() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public android.view.View onCreateView(@org.jetbrains.annotations.NotNull()
    android.view.LayoutInflater inflater, @org.jetbrains.annotations.Nullable()
    android.view.ViewGroup container, @org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
        return null;
    }
    
    @java.lang.Override()
    public void onViewCreated(@org.jetbrains.annotations.NotNull()
    android.view.View view, @org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void loadCurrentUserId() {
    }
    
    private final void setupCategoryFilters() {
    }
    
    private final void setupRecyclerView() {
    }
    
    private final void updateCategorySelection(java.lang.Integer selectedId) {
    }
    
    private final void filterProducts() {
    }
    
    private final void setupObservers() {
    }
    
    private final void setupListeners() {
    }
    
    @java.lang.Override()
    public void onResume() {
    }
    
    @java.lang.Override()
    public void onDestroyView() {
    }
}