package com.app.clothexchange.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.clothexchange.R
import com.app.clothexchange.data.model.Comment
import com.app.clothexchange.utils.formatTimeAgo
import com.google.android.material.imageview.ShapeableImageView

class CommentAdapter(
    private val currentUserId: Int,
    private val onReplyClick: (Comment) -> Unit,
    private val onDeleteClick: (Comment) -> Unit
) : ListAdapter<Comment, CommentAdapter.CommentViewHolder>(CommentDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CommentViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_comment, parent, false)
        return CommentViewHolder(view)
    }

    override fun onBindViewHolder(holder: CommentViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class CommentViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val ivAvatar: ShapeableImageView = itemView.findViewById(R.id.iv_comment_avatar)
        private val tvUserName: TextView = itemView.findViewById(R.id.tv_comment_user_name)
        private val tvContent: TextView = itemView.findViewById(R.id.tv_comment_content)
        private val tvTime: TextView = itemView.findViewById(R.id.tv_comment_time)
        private val btnReply: TextView = itemView.findViewById(R.id.btn_reply)
        private val btnDelete: ImageButton = itemView.findViewById(R.id.btn_delete_comment)
        private val rvReplies: RecyclerView = itemView.findViewById(R.id.rv_replies)

        fun bind(comment: Comment) {
            // Load user avatar (placeholder for now)
            ivAvatar.setImageResource(R.drawable.ic_profile_placeholder)
            
            tvUserName.text = comment.user?.full_name ?: "Ẩn danh"
            tvContent.text = comment.content
            tvTime.text = formatTimeAgo(comment.created_at)
            
            // Show/hide delete button for comment owner
            btnDelete.visibility = if (comment.user_id == currentUserId) View.VISIBLE else View.GONE
            
            // Set click listeners
            btnReply.setOnClickListener { onReplyClick(comment) }
            btnDelete.setOnClickListener { onDeleteClick(comment) }
            
            // Handle replies
            if (comment.replies?.isNotEmpty() == true) {
                rvReplies.visibility = View.VISIBLE
                
                // Set layout manager if not already set
                if (rvReplies.layoutManager == null) {
                    rvReplies.layoutManager = LinearLayoutManager(itemView.context)
                }
                
                // Create and set adapter for replies
                val replyAdapter = CommentAdapter(currentUserId, onReplyClick, onDeleteClick)
                rvReplies.adapter = replyAdapter
                replyAdapter.submitList(comment.replies)
                
                android.util.Log.d("CommentAdapter", "Comment ${comment.id} has ${comment.replies.size} replies")
            } else {
                rvReplies.visibility = View.GONE
                rvReplies.adapter = null
            }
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
