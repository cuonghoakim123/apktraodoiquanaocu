package com.app.clothexchange.ui.main.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.clothexchange.ClothExchangeApp
import com.app.clothexchange.data.model.Category
import com.app.clothexchange.data.model.Comment
import com.app.clothexchange.data.model.Product
import com.app.clothexchange.databinding.FragmentHomeBinding
import com.app.clothexchange.ui.adapter.CategoryFilterAdapter
import com.app.clothexchange.ui.adapter.CategoryFilterItem
import com.app.clothexchange.ui.adapter.ProductGridAdapter
import com.app.clothexchange.ui.product.AddProductActivity
import com.app.clothexchange.ui.product.ProductDetailActivity
import com.app.clothexchange.utils.Resource
import com.app.clothexchange.utils.showToast
import com.app.clothexchange.viewmodel.ProductViewModel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    
    private val productViewModel: ProductViewModel by viewModels()
    
    private lateinit var productGridAdapter: ProductGridAdapter
    private lateinit var categoryFilterAdapter: CategoryFilterAdapter
    private var currentUserId: Int = 0
    private val currentProducts = mutableListOf<Product>()
    private var selectedCategoryId: Int? = null
    private var searchQuery: String = ""

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        loadCurrentUserId()
        setupCategoryFilters()
        setupRecyclerView()
        setupObservers()
        setupListeners()
        
        productViewModel.getProducts()
        productViewModel.getCategories()
    }

    private fun loadCurrentUserId() {
        lifecycleScope.launch {
            val preferencesManager = ClothExchangeApp.instance.preferencesManager
            val userIdStr = preferencesManager.userId.first()
            currentUserId = userIdStr?.toIntOrNull() ?: 0
        }
    }

    private fun setupCategoryFilters() {
        categoryFilterAdapter = CategoryFilterAdapter { category ->
            selectedCategoryId = category.id
            updateCategorySelection(category.id)
            filterProducts()
        }
        
        binding.recyclerViewCategories.apply {
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            adapter = categoryFilterAdapter
        }
    }

    private fun setupRecyclerView() {
        productGridAdapter = ProductGridAdapter { product ->
            try {
                if (product.id > 0) {
                    val intent = Intent(requireContext(), ProductDetailActivity::class.java).apply {
                        putExtra("PRODUCT_ID", product.id)
                    }
                    startActivity(intent)
                    activity?.overridePendingTransition(
                        com.app.clothexchange.R.anim.slide_in_right,
                        android.R.anim.fade_out
                    )
                } else {
                    android.util.Log.e("HomeFragment", "Invalid product ID: ${product.id}")
                    requireContext().showToast("Lỗi: Sản phẩm không hợp lệ")
                }
            } catch (e: Exception) {
                android.util.Log.e("HomeFragment", "Error opening product detail", e)
                e.printStackTrace()
                try {
                    requireContext().showToast("Lỗi: Không thể mở chi tiết sản phẩm")
                } catch (ex: Exception) {
                    android.util.Log.e("HomeFragment", "Error showing toast", ex)
                }
            }
        }
        
        binding.recyclerViewProducts.apply {
            layoutManager = GridLayoutManager(requireContext(), 2)
            adapter = productGridAdapter
            
            itemAnimator = androidx.recyclerview.widget.DefaultItemAnimator().apply {
                addDuration = 300
                removeDuration = 300
                moveDuration = 300
                changeDuration = 300
            }
        }
    }

    private fun updateCategorySelection(selectedId: Int?) {
        val currentList = categoryFilterAdapter.currentList.toMutableList()
        currentList.forEachIndexed { index, item ->
            currentList[index] = item.copy(isSelected = item.id == selectedId)
        }
        categoryFilterAdapter.submitList(currentList)
    }

    private fun filterProducts() {
        val filtered = currentProducts.filter { product ->
            // Filter by category
            val matchesCategory = selectedCategoryId == null || product.category_id == selectedCategoryId
            
            // Filter by search query
            val matchesSearch = searchQuery.isEmpty() || 
                product.title.contains(searchQuery, ignoreCase = true) ||
                product.description?.contains(searchQuery, ignoreCase = true) == true
            
            matchesCategory && matchesSearch
        }
        productGridAdapter.submitList(filtered)
    }

    private fun setupObservers() {
        productViewModel.productsResult.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.progressBar.visibility = View.VISIBLE
                    binding.recyclerViewProducts.visibility = View.GONE
                }
                is Resource.Success -> {
                    binding.progressBar.visibility = View.GONE
                    binding.recyclerViewProducts.visibility = View.VISIBLE
                    resource.data?.let { products ->
                        currentProducts.clear()
                        currentProducts.addAll(products)
                        filterProducts()
                    }
                }
                is Resource.Error -> {
                    binding.progressBar.visibility = View.GONE
                    requireContext().showToast(resource.message ?: "Lỗi tải sản phẩm")
                }
            }
        }

        productViewModel.categoriesResult.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Success -> {
                    resource.data?.let { categories ->
                        val categoryItems = mutableListOf<CategoryFilterItem>().apply {
                            // Add "Tất cả" option first
                            add(CategoryFilterItem(null, "Tất cả", isSelected = true))
                            // Add categories
                            addAll(categories.map { CategoryFilterItem(it.id, it.name, false) })
                        }
                        categoryFilterAdapter.submitList(categoryItems)
                    }
                }
                is Resource.Error -> {
                    // Show default "Tất cả" option
                    categoryFilterAdapter.submitList(listOf(CategoryFilterItem(null, "Tất cả", true)))
                }
                else -> {}
            }
        }
    }

    private fun setupListeners() {
        // Search functionality
        binding.etSearch.setOnEditorActionListener { _, _, _ ->
            searchQuery = binding.etSearch.text.toString().trim()
            filterProducts()
            true
        }
        
        binding.etSearch.addTextChangedListener(object : android.text.TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: android.text.Editable?) {
                searchQuery = s?.toString()?.trim() ?: ""
                filterProducts()
            }
        })

        binding.fabAddProduct.setOnClickListener {
            binding.fabAddProduct.animate()
                .scaleX(0.9f)
                .scaleY(0.9f)
                .rotation(90f)
                .setDuration(200)
                .withEndAction {
                    binding.fabAddProduct.animate()
                        .scaleX(1f)
                        .scaleY(1f)
                        .rotation(0f)
                        .setDuration(200)
                        .start()
                    startActivity(Intent(requireContext(), AddProductActivity::class.java))
                }
                .start()
        }
        
        binding.swipeRefresh.setOnRefreshListener {
            productViewModel.getProducts()
            productViewModel.getCategories()
            binding.swipeRefresh.isRefreshing = false
        }
        
        binding.fabAddProduct.post {
            binding.fabAddProduct.scaleX = 0f
            binding.fabAddProduct.scaleY = 0f
            binding.fabAddProduct.animate()
                .scaleX(1f)
                .scaleY(1f)
                .setDuration(400)
                .setInterpolator(android.view.animation.OvershootInterpolator())
                .start()
        }
    }

    override fun onResume() {
        super.onResume()
        productViewModel.getProducts()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}




