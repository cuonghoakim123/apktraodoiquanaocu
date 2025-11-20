package com.app.clothexchange.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.clothexchange.R
import com.app.clothexchange.data.model.Order
import com.app.clothexchange.databinding.ItemOrderBinding
import com.app.clothexchange.utils.formatPrice
import com.app.clothexchange.utils.formatTimeAgo
import com.app.clothexchange.utils.loadImage

class OrderAdapter(
    private val onItemClick: (Order) -> Unit
) : ListAdapter<Order, OrderAdapter.OrderViewHolder>(OrderDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        val binding = ItemOrderBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return OrderViewHolder(binding, onItemClick)
    }

    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class OrderViewHolder(
        private val binding: ItemOrderBinding,
        private val onItemClick: (Order) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(order: Order) {
            binding.apply {
                // Product info
                order.product?.let { product ->
                    product.images?.firstOrNull()?.let {
                        ivProductImage.loadImage(it.image_url)
                    }
                    tvProductTitle.text = product.title
                    tvProductPrice.text = if (product.is_exchange) {
                        "Trao đổi"
                    } else {
                        product.price?.formatPrice() ?: "Liên hệ"
                    }
                }

                // Order status
                tvOrderStatus.text = getStatusText(order.status)
                tvOrderStatus.setTextColor(getStatusColor(order.status))

                // Time
                tvOrderTime.text = formatTimeAgo(order.created_at)

                // Click listener
                root.setOnClickListener {
                    onItemClick(order)
                }
            }
        }

        private fun getStatusText(status: String): String {
            return when (status) {
                "pending" -> "Chờ xác nhận"
                "accepted" -> "Đã chấp nhận"
                "rejected" -> "Đã từ chối"
                "completed" -> "Đã hoàn thành"
                "cancelled" -> "Đã hủy"
                else -> status
            }
        }

        private fun getStatusColor(status: String): Int {
            val context = binding.root.context
            return when (status) {
                "pending" -> context.resources.getColor(R.color.warning, context.theme)
                "accepted" -> context.resources.getColor(R.color.info, context.theme)
                "rejected" -> context.resources.getColor(R.color.error, context.theme)
                "completed" -> context.resources.getColor(R.color.success, context.theme)
                "cancelled" -> context.resources.getColor(R.color.text_secondary, context.theme)
                else -> context.resources.getColor(R.color.text_primary, context.theme)
            }
        }
    }

    class OrderDiffCallback : DiffUtil.ItemCallback<Order>() {
        override fun areItemsTheSame(oldItem: Order, newItem: Order): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Order, newItem: Order): Boolean {
            return oldItem == newItem
        }
    }
}

