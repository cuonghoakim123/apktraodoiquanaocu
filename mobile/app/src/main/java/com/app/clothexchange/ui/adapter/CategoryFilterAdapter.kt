package com.app.clothexchange.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.clothexchange.data.model.Category
import com.app.clothexchange.databinding.ItemCategoryFilterBinding

data class CategoryFilterItem(
    val id: Int?,
    val name: String,
    val isSelected: Boolean = false
)

class CategoryFilterAdapter(
    private val onCategoryClick: (CategoryFilterItem) -> Unit
) : ListAdapter<CategoryFilterItem, CategoryFilterAdapter.CategoryFilterViewHolder>(
    CategoryFilterDiffCallback()
) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryFilterViewHolder {
        val binding = ItemCategoryFilterBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CategoryFilterViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CategoryFilterViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class CategoryFilterViewHolder(
        private val binding: ItemCategoryFilterBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: CategoryFilterItem) {
            binding.btnCategory.text = item.name
            
            // Update button style based on selection
            if (item.isSelected) {
                // Selected: blue pill with white text
                binding.btnCategory.backgroundTintList = android.content.res.ColorStateList.valueOf(
                    binding.root.context.getColor(com.app.clothexchange.R.color.primary)
                )
                binding.btnCategory.setTextColor(
                    binding.root.context.getColor(android.R.color.white)
                )
                binding.btnCategory.strokeWidth = 0
                binding.btnCategory.strokeColor = null
            } else {
                // Not selected: transparent with grey text
                binding.btnCategory.backgroundTintList = android.content.res.ColorStateList.valueOf(
                    android.graphics.Color.TRANSPARENT
                )
                binding.btnCategory.setTextColor(
                    binding.root.context.getColor(android.R.color.darker_gray)
                )
                binding.btnCategory.strokeWidth = 0
                binding.btnCategory.strokeColor = null
            }

            binding.root.setOnClickListener {
                onCategoryClick(item)
            }
        }
    }

    class CategoryFilterDiffCallback : DiffUtil.ItemCallback<CategoryFilterItem>() {
        override fun areItemsTheSame(oldItem: CategoryFilterItem, newItem: CategoryFilterItem): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: CategoryFilterItem, newItem: CategoryFilterItem): Boolean {
            return oldItem == newItem
        }
    }
}

