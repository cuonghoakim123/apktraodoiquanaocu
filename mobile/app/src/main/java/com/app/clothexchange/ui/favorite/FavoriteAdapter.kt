package com.app.clothexchange.ui.favorite

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.clothexchange.databinding.ItemProductBinding
import com.app.clothexchange.data.api.Favorite
import com.app.clothexchange.utils.formatPrice
import com.app.clothexchange.utils.loadImage

class FavoriteAdapter(
    private val onItemClick: (Favorite) -> Unit,
    private val onRemoveClick: (Favorite) -> Unit
) : ListAdapter<Favorite, FavoriteAdapter.FavoriteViewHolder>(FavoriteDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FavoriteViewHolder {
        val binding = ItemProductBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return FavoriteViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FavoriteViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class FavoriteViewHolder(
        private val binding: ItemProductBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(favorite: Favorite) {
            val product = favorite.product
            
            binding.apply {
                tvTitle.text = product?.title ?: "Unknown Product"
                tvPrice.text = if (product?.is_exchange == true) {
                    "Trao đổi"
                } else {
                    product?.price?.formatPrice() ?: "Liên hệ"
                }
                tvCondition.text = product?.condition_status ?: "Unknown"
                
                // Load first image
                product?.images?.firstOrNull()?.let {
                    ivProduct.loadImage(it.image_url)
                }
                
                root.setOnClickListener {
                    onItemClick(favorite)
                }
                
                // Long click to remove from favorites
                root.setOnLongClickListener {
                    onRemoveClick(favorite)
                    true
                }
            }
        }
    }

    class FavoriteDiffCallback : DiffUtil.ItemCallback<Favorite>() {
        override fun areItemsTheSame(oldItem: Favorite, newItem: Favorite): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Favorite, newItem: Favorite): Boolean {
            return oldItem == newItem
        }
    }
}
