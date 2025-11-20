package com.app.clothexchange.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.clothexchange.R
import com.app.clothexchange.data.model.Comment
import com.app.clothexchange.data.model.Product
import com.app.clothexchange.databinding.ItemProductFeedBinding
import com.app.clothexchange.utils.formatPrice
import com.app.clothexchange.utils.formatTimeAgo
import com.app.clothexchange.utils.loadImage
import com.google.android.material.imageview.ShapeableImageView

class ProductFeedAdapter(
    private val currentUserId: Int,
    private val onItemClick: (Product) -> Unit,
    private val onCommentClick: (Product) -> Unit,
    private val onViewAllCommentsClick: (Product) -> Unit,
    private val onSendComment: (Product, String) -> Unit,
    private val onCommentReply: (Product, Comment) -> Unit,
    private val onCommentDelete: (Product, Int) -> Unit
) : ListAdapter<Product, ProductFeedAdapter.ProductFeedViewHolder>(ProductFeedDiffCallback()) {

    // Store comments for each product
    private val productCommentsMap = mutableMapOf<Int, List<Comment>>()
    
    // Store favorite status for each product
    private val productFavoriteMap = mutableMapOf<Int, Boolean>()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductFeedViewHolder {
        val binding = ItemProductFeedBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ProductFeedViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProductFeedViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    fun updateComments(productId: Int, comments: List<Comment>) {
        productCommentsMap[productId] = comments
        // Find and update the view holder for this product
        for (i in 0 until itemCount) {
            if (getItem(i).id == productId) {
                notifyItemChanged(i)
                break
            }
        }
    }

    fun updateFavoriteStatus(productId: Int, isFavorite: Boolean) {
        productFavoriteMap[productId] = isFavorite
        // Find and update the view holder for this product
        for (i in 0 until itemCount) {
            if (getItem(i).id == productId) {
                notifyItemChanged(i)
                break
            }
        }
    }

    fun isProductFavorite(productId: Int): Boolean {
        return productFavoriteMap[productId] ?: false
    }

    inner class ProductFeedViewHolder(
        private val binding: ItemProductFeedBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        private lateinit var commentPreviewAdapter: CommentPreviewAdapter

        fun bind(product: Product) {
            // Add click animation
            binding.root.setOnClickListener {
                // Scale animation on click
                binding.root.animate()
                    .scaleX(0.98f)
                    .scaleY(0.98f)
                    .setDuration(100)
                    .withEndAction {
                        binding.root.animate()
                            .scaleX(1f)
                            .scaleY(1f)
                            .setDuration(100)
                            .start()
                        onItemClick(product)
                    }
                    .start()
            }
            
            binding.apply {
                // Seller info
                tvSellerName.text = product.user?.full_name ?: "Người bán"
                tvProductTime.text = formatTimeAgo(product.created_at)
                
                product.user?.avatar_url?.let {
                    ivSellerAvatar.loadImage(it)
                } ?: ivSellerAvatar.setImageResource(R.drawable.ic_profile_placeholder)

                // Product image
                product.images?.firstOrNull()?.let {
                    ivProduct.loadImage(it.image_url)
                }

                // Product info
                tvTitle.text = product.title
                tvPrice.text = if (product.is_exchange) {
                    "Trao đổi"
                } else {
                    product.price?.formatPrice() ?: "Liên hệ"
                }
                
                product.description?.let {
                    tvDescription.text = it
                    tvDescription.visibility = View.VISIBLE
                } ?: run {
                    tvDescription.visibility = View.GONE
                }

                tvCondition.text = product.condition_status

                // Comments
                val comments = productCommentsMap[product.id] ?: emptyList()
                val topLevelComments = comments.filter { it.parent_id == null }
                
                if (topLevelComments.isNotEmpty()) {
                    // Setup comments preview adapter once
                    if (rvCommentsPreview.adapter == null) {
                        commentPreviewAdapter = CommentPreviewAdapter(currentUserId) { comment ->
                            onCommentReply(product, comment)
                        }
                        rvCommentsPreview.layoutManager = LinearLayoutManager(root.context)
                        rvCommentsPreview.adapter = commentPreviewAdapter
                    }
                    
                    // Show first 2 comments
                    val previewComments = topLevelComments.take(2)
                    (rvCommentsPreview.adapter as? CommentPreviewAdapter)?.submitList(previewComments)
                    
                    layoutCommentsPreview.visibility = View.VISIBLE
                    
                    // Show "View all" if there are more than 2 comments
                    if (topLevelComments.size > 2) {
                        tvViewAllComments.visibility = View.VISIBLE
                        tvViewAllComments.text = "Xem thêm ${topLevelComments.size - 2} bình luận"
                    } else {
                        tvViewAllComments.visibility = View.GONE
                    }
                    
                    // Update comments count
                    tvCommentsCount.text = "${topLevelComments.size} bình luận"
                    layoutStats.visibility = View.VISIBLE
                } else {
                    layoutCommentsPreview.visibility = View.GONE
                    layoutStats.visibility = View.GONE
                    tvCommentsCount.text = "0 bình luận"
                }

                // Comment button with animation
                btnComment.setOnClickListener {
                    btnComment.animate()
                        .scaleX(0.95f)
                        .scaleY(0.95f)
                        .setDuration(100)
                        .withEndAction {
                            btnComment.animate()
                                .scaleX(1f)
                                .scaleY(1f)
                                .setDuration(100)
                                .start()
                            onCommentClick(product)
                        }
                        .start()
                }
                tvViewAllComments.setOnClickListener { onViewAllCommentsClick(product) }
                
                // Send comment
                etCommentInput.setOnFocusChangeListener { _, hasFocus ->
                    btnSendComment.visibility = if (hasFocus) View.VISIBLE else View.GONE
                }
                
                btnSendComment.setOnClickListener {
                    val commentText = etCommentInput.text?.toString()?.trim()
                    if (!commentText.isNullOrEmpty()) {
                        // Animate button press
                        btnSendComment.animate()
                            .scaleX(0.9f)
                            .scaleY(0.9f)
                            .setDuration(100)
                            .withEndAction {
                                btnSendComment.animate()
                                    .scaleX(1f)
                                    .scaleY(1f)
                                    .setDuration(100)
                                    .start()
                                onSendComment(product, commentText)
                                etCommentInput.text?.clear()
                                etCommentInput.clearFocus()
                            }
                            .start()
                    }
                }

                // Show/hide comment input based on login status
                if (currentUserId > 0) {
                    ivCurrentUserAvatar.visibility = View.VISIBLE
                    etCommentInput.isEnabled = true
                } else {
                    ivCurrentUserAvatar.visibility = View.GONE
                    etCommentInput.isEnabled = false
                    etCommentInput.hint = "Đăng nhập để bình luận"
                }
            }
        }
    }

    class ProductFeedDiffCallback : DiffUtil.ItemCallback<Product>() {
        override fun areItemsTheSame(oldItem: Product, newItem: Product): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Product, newItem: Product): Boolean {
            return oldItem == newItem
        }
    }
}

// Simple adapter for comment preview (no reply, no delete in preview)
class CommentPreviewAdapter(
    private val currentUserId: Int,
    private val onReplyClick: (Comment) -> Unit
) : ListAdapter<Comment, CommentPreviewAdapter.CommentPreviewViewHolder>(CommentDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CommentPreviewViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_comment_preview, parent, false)
        return CommentPreviewViewHolder(view)
    }

    override fun onBindViewHolder(holder: CommentPreviewViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class CommentPreviewViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvUserName: android.widget.TextView = itemView.findViewById(R.id.tv_comment_user_name)
        private val tvContent: android.widget.TextView = itemView.findViewById(R.id.tv_comment_content)

        fun bind(comment: Comment) {
            tvUserName.text = comment.user?.full_name ?: "Ẩn danh"
            tvContent.text = comment.content
            
            // Make clickable for reply
            itemView.setOnClickListener {
                onReplyClick(comment)
            }
        }
    }

    class CommentDiffCallback : DiffUtil.ItemCallback<Comment>() {
        override fun areItemsTheSame(oldItem: Comment, newItem: Comment): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Comment, newItem: Comment): Boolean {
            return oldItem == newItem
        }
    }
}

