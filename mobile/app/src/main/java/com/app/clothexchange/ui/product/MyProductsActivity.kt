package com.app.clothexchange.ui.product

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import com.app.clothexchange.ClothExchangeApp
import com.app.clothexchange.databinding.ActivityMyProductsBinding
import com.app.clothexchange.ui.adapter.ProductFeedAdapter
import com.app.clothexchange.utils.Resource
import com.app.clothexchange.utils.showToast
import com.app.clothexchange.viewmodel.ProductViewModel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class MyProductsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMyProductsBinding
    private val viewModel: ProductViewModel by viewModels()
    private lateinit var productAdapter: ProductFeedAdapter
    private var currentUserId: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMyProductsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupRecyclerView()
        setupObservers()
        loadCurrentUserId()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)
        supportActionBar?.title = "Sản phẩm của tôi"
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }

    private fun loadCurrentUserId() {
        lifecycleScope.launch {
            try {
                val preferencesManager = ClothExchangeApp.instance.preferencesManager
                val userIdStr = preferencesManager.userId.first()
                currentUserId = userIdStr?.toIntOrNull() ?: 0

                // Update adapter with current userId
                productAdapter = ProductFeedAdapter(
                    currentUserId = currentUserId,
                    onItemClick = { product ->
                        val intent = Intent(this@MyProductsActivity, ProductDetailActivity::class.java)
                        intent.putExtra("PRODUCT_ID", product.id)
                        startActivity(intent)
                    },
                    onCommentClick = { product ->
                        // Open comment dialog if needed
                    },
                    onViewAllCommentsClick = { product ->
                        // Open comment dialog if needed
                    },
                    onSendComment = { product, commentText ->
                        // Handle send comment if needed
                    },
                    onCommentReply = { product, comment ->
                        // Handle reply if needed
                    },
                    onCommentDelete = { product, commentId ->
                        // Handle delete if needed
                    }
                )
                binding.recyclerViewProducts.adapter = productAdapter

                if (currentUserId > 0) {
                    // Load products of current user (all status - pass empty string to get all)
                    viewModel.getProducts(userId = currentUserId, status = "")
                } else {
                    binding.progressBar.visibility = View.GONE
                    binding.recyclerViewProducts.visibility = View.GONE
                    binding.tvEmpty.visibility = View.VISIBLE
                    binding.tvEmpty.text = "Vui lòng đăng nhập để xem sản phẩm của bạn"
                }
            } catch (e: Exception) {
                android.util.Log.e("MyProductsActivity", "Error loading user ID: ${e.message}", e)
                binding.progressBar.visibility = View.GONE
                binding.recyclerViewProducts.visibility = View.GONE
                binding.tvEmpty.visibility = View.VISIBLE
                binding.tvEmpty.text = "Lỗi: ${e.message}"
            }
        }
    }

    private fun setupRecyclerView() {
        // Adapter will be created in loadCurrentUserId() after userId is loaded
        binding.recyclerViewProducts.layoutManager = GridLayoutManager(this@MyProductsActivity, 2)
    }

    private fun setupObservers() {
        viewModel.productsResult.observe(this) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.progressBar.visibility = View.VISIBLE
                    binding.recyclerViewProducts.visibility = View.GONE
                    binding.tvEmpty.visibility = View.GONE
                }
                is Resource.Success -> {
                    binding.progressBar.visibility = View.GONE
                    resource.data?.let { products ->
                        if (products.isEmpty()) {
                            binding.recyclerViewProducts.visibility = View.GONE
                            binding.tvEmpty.visibility = View.VISIBLE
                            binding.tvEmpty.text = "Bạn chưa có sản phẩm nào"
                        } else {
                            binding.recyclerViewProducts.visibility = View.VISIBLE
                            binding.tvEmpty.visibility = View.GONE
                            productAdapter.submitList(products)
                        }
                    }
                }
                is Resource.Error -> {
                    binding.progressBar.visibility = View.GONE
                    binding.recyclerViewProducts.visibility = View.GONE
                    binding.tvEmpty.visibility = View.VISIBLE
                    binding.tvEmpty.text = resource.message ?: "Lỗi tải sản phẩm"
                    showToast(resource.message ?: "Lỗi tải sản phẩm")
                }
            }
        }
    }
}

