package com.app.clothexchange.ui.order

import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.clothexchange.databinding.ActivityOrderBinding
import com.app.clothexchange.ui.adapter.OrderAdapter
import com.app.clothexchange.utils.Resource
import com.app.clothexchange.utils.showToast
import com.app.clothexchange.viewmodel.OrderViewModel

class OrderActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOrderBinding
    private val viewModel: OrderViewModel by viewModels()
    private lateinit var orderAdapter: OrderAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOrderBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupRecyclerView()
        setupObservers()
        
        viewModel.getOrders()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)
        supportActionBar?.title = "Đơn hàng của tôi"
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }

    private fun setupRecyclerView() {
        orderAdapter = OrderAdapter { order ->
            // Handle order click - could open order detail
        }
        
        binding.recyclerViewOrders.apply {
            layoutManager = LinearLayoutManager(this@OrderActivity)
            adapter = orderAdapter
        }
    }

    private fun setupObservers() {
        viewModel.ordersResult.observe(this) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.progressBar.visibility = View.VISIBLE
                    binding.recyclerViewOrders.visibility = View.GONE
                }
                is Resource.Success -> {
                    binding.progressBar.visibility = View.GONE
                    binding.recyclerViewOrders.visibility = View.VISIBLE
                    resource.data?.let { orders ->
                        if (orders.isEmpty()) {
                            binding.tvEmpty.visibility = View.VISIBLE
                            binding.recyclerViewOrders.visibility = View.GONE
                        } else {
                            binding.tvEmpty.visibility = View.GONE
                            orderAdapter.submitList(orders)
                        }
                    }
                }
                is Resource.Error -> {
                    binding.progressBar.visibility = View.GONE
                    showToast(resource.message ?: "Lỗi tải đơn hàng")
                }
            }
        }
    }
}

