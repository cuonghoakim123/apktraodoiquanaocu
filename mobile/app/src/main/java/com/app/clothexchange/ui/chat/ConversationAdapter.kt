package com.app.clothexchange.ui.chat

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.clothexchange.data.model.Conversation
import com.app.clothexchange.databinding.ItemConversationBinding
import com.app.clothexchange.utils.loadImage
import java.text.SimpleDateFormat
import java.util.*

class ConversationAdapter(
    private val currentUserId: Int,
    private val onConversationClick: (Conversation) -> Unit
) : ListAdapter<Conversation, ConversationAdapter.ConversationViewHolder>(ConversationDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ConversationViewHolder {
        val binding = ItemConversationBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ConversationViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ConversationViewHolder, position: Int) {
        holder.bind(getItem(position), currentUserId, onConversationClick)
    }

    class ConversationViewHolder(
        private val binding: ItemConversationBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(conversation: Conversation, currentUserId: Int, onConversationClick: (Conversation) -> Unit) {
            // Determine other user (not current user)
            val otherUser = if (conversation.user1?.id == currentUserId) {
                conversation.user2
            } else {
                conversation.user1
            }

            binding.apply {
                tvName.text = otherUser?.full_name ?: "Unknown User"
                tvLastMessage.text = conversation.last_message ?: "Chưa có tin nhắn"
                tvTime.text = formatTime(conversation.last_message_at)

                // Load avatar
                otherUser?.avatar_url?.let { avatarUrl ->
                    ivAvatar.loadImage(avatarUrl)
                }

                root.setOnClickListener {
                    onConversationClick(conversation)
                }
            }
        }

        private fun formatTime(timestamp: String): String {
            return try {
                val inputFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault())
                inputFormat.timeZone = TimeZone.getTimeZone("UTC")
                val date = inputFormat.parse(timestamp)
                
                val outputFormat = SimpleDateFormat("HH:mm", Locale.getDefault())
                date?.let { outputFormat.format(it) } ?: timestamp
            } catch (e: Exception) {
                try {
                    val inputFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault())
                    val date = inputFormat.parse(timestamp)
                    val outputFormat = SimpleDateFormat("HH:mm", Locale.getDefault())
                    date?.let { outputFormat.format(it) } ?: timestamp
                } catch (e: Exception) {
                    timestamp
                }
            }
        }
    }

    class ConversationDiffCallback : DiffUtil.ItemCallback<Conversation>() {
        override fun areItemsTheSame(oldItem: Conversation, newItem: Conversation): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Conversation, newItem: Conversation): Boolean {
            return oldItem == newItem
        }
    }
}
