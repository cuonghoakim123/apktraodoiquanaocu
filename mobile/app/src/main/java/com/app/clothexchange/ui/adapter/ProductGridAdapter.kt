package com.app.clothexchange.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.clothexchange.data.model.Product
import com.app.clothexchange.databinding.ItemProductGridBinding
import com.app.clothexchange.utils.loadImage
import com.app.clothexchange.utils.formatPrice

class ProductGridAdapter(
    private val onItemClick: (Product) -> Unit
) : ListAdapter<Product, ProductGridAdapter.ProductGridViewHolder>(ProductGridDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductGridViewHolder {
        val binding = ItemProductGridBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ProductGridViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProductGridViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ProductGridViewHolder(
        private val binding: ItemProductGridBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(product: Product) {
            try {
                // Load product image
                val primaryImage = product.images?.firstOrNull { it.is_primary }?.image_url
                    ?: product.images?.firstOrNull()?.image_url
                binding.ivProduct.loadImage(primaryImage)

                // Set product name
                binding.tvTitle.text = product.title

                // Set price - handle exchange mode
                if (product.is_exchange) {
                    binding.tvPrice.text = "Trao đổi"
                } else {
                    binding.tvPrice.text = product.price?.formatPrice() ?: "Liên hệ"
                }

                binding.root.setOnClickListener {
                    try {
                        if (product.id > 0) {
                            onItemClick(product)
                        } else {
                            android.util.Log.e("ProductGridAdapter", "Invalid product ID: ${product.id}")
                        }
                    } catch (e: Exception) {
                        android.util.Log.e("ProductGridAdapter", "Error on product click", e)
                        e.printStackTrace()
                    }
                }
            } catch (e: Exception) {
                android.util.Log.e("ProductGridAdapter", "Error binding product", e)
                e.printStackTrace()
            }
        }
    }

    class ProductGridDiffCallback : DiffUtil.ItemCallback<Product>() {
        override fun areItemsTheSame(oldItem: Product, newItem: Product): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Product, newItem: Product): Boolean {
            return oldItem == newItem
        }
    }
}

