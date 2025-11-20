package com.app.clothexchange.ui.main.fragments

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.GridLayoutManager
import com.app.clothexchange.databinding.FragmentFavoriteBinding
import com.app.clothexchange.ui.favorite.FavoriteAdapter
import com.app.clothexchange.ui.product.ProductDetailActivity
import com.app.clothexchange.utils.Resource
import com.app.clothexchange.utils.showToast
import com.app.clothexchange.viewmodel.FavoriteViewModel

class FavoriteFragment : Fragment() {

    private var _binding: FragmentFavoriteBinding? = null
    private val binding get() = _binding!!
    
    private val viewModel: FavoriteViewModel by viewModels()
    private lateinit var favoriteAdapter: FavoriteAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFavoriteBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupRecyclerView()
        setupObservers()
        setupListeners()
        
        // Load favorites
        loadFavorites()
    }
    
    override fun onResume() {
        super.onResume()
        // Refresh favorites when returning to fragment
        loadFavorites()
    }

    private fun setupRecyclerView() {
        favoriteAdapter = FavoriteAdapter(
            onItemClick = { favorite ->
                // Open product detail
                val intent = Intent(requireContext(), ProductDetailActivity::class.java)
                intent.putExtra("PRODUCT_ID", favorite.product_id)
                startActivity(intent)
            },
            onRemoveClick = { favorite ->
                // Show remove confirmation
                showRemoveConfirmDialog(favorite)
            }
        )
        
        binding.recyclerViewFavorites.apply {
            layoutManager = GridLayoutManager(requireContext(), 2)
            adapter = favoriteAdapter
        }
    }

    private fun setupObservers() {
        viewModel.favoritesResult.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.progressBar.visibility = View.VISIBLE
                    binding.recyclerViewFavorites.visibility = View.GONE
                    binding.tvPlaceholder.visibility = View.GONE
                }
                is Resource.Success -> {
                    binding.progressBar.visibility = View.GONE
                    
                    val favorites = resource.data ?: emptyList()
                    if (favorites.isEmpty()) {
                        binding.recyclerViewFavorites.visibility = View.GONE
                        binding.tvPlaceholder.visibility = View.VISIBLE
                    } else {
                        binding.recyclerViewFavorites.visibility = View.VISIBLE
                        binding.tvPlaceholder.visibility = View.GONE
                        favoriteAdapter.submitList(favorites)
                    }
                    
                    binding.swipeRefresh.isRefreshing = false
                }
                is Resource.Error -> {
                    binding.progressBar.visibility = View.GONE
                    binding.recyclerViewFavorites.visibility = View.GONE
                    binding.tvPlaceholder.visibility = View.VISIBLE
                    binding.tvPlaceholder.text = "Không thể tải danh sách yêu thích\n${resource.message}"
                    binding.swipeRefresh.isRefreshing = false
                    requireContext().showToast(resource.message ?: "Lỗi tải dữ liệu")
                }
            }
        }
        
        viewModel.removeFavoriteResult.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    // Show loading if needed
                }
                is Resource.Success -> {
                    requireContext().showToast("Đã xóa khỏi yêu thích")
                    // Reload favorites
                    loadFavorites()
                }
                is Resource.Error -> {
                    requireContext().showToast(resource.message ?: "Xóa yêu thích thất bại")
                }
            }
        }
    }

    private fun setupListeners() {
        binding.swipeRefresh.setOnRefreshListener {
            loadFavorites()
        }
    }
    
    private fun loadFavorites() {
        viewModel.getFavorites()
    }
    
    private fun showRemoveConfirmDialog(favorite: com.app.clothexchange.data.api.Favorite) {
        AlertDialog.Builder(requireContext())
            .setTitle("Xóa khỏi yêu thích")
            .setMessage("Bạn có chắc muốn xóa \"${favorite.product?.title}\" khỏi danh sách yêu thích?")
            .setPositiveButton("Xóa") { _, _ ->
                viewModel.removeFavorite(favorite.product_id)
            }
            .setNegativeButton("Hủy", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}


