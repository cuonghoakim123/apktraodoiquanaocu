package com.app.clothexchange.ui.chat

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.clothexchange.data.model.Message
import com.app.clothexchange.databinding.ItemMessageBinding
import java.text.SimpleDateFormat
import java.util.*

class MessageAdapter(
    private val currentUserId: Int
) : ListAdapter<Message, MessageAdapter.MessageViewHolder>(MessageDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MessageViewHolder {
        val binding = ItemMessageBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return MessageViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MessageViewHolder, position: Int) {
        holder.bind(getItem(position), currentUserId)
    }

    class MessageViewHolder(
        private val binding: ItemMessageBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(message: Message, currentUserId: Int) {
            val isMyMessage = message.sender_id == currentUserId

            if (isMyMessage) {
                // Show my message (right side)
                binding.cardMessageMe.visibility = View.VISIBLE
                binding.cardMessageOther.visibility = View.GONE
                binding.tvMessageMe.text = message.content
                binding.tvTimeMe.text = formatTime(message.created_at)
            } else {
                // Show other's message (left side)
                binding.cardMessageMe.visibility = View.GONE
                binding.cardMessageOther.visibility = View.VISIBLE
                binding.tvMessageOther.text = message.content
                binding.tvTimeOther.text = formatTime(message.created_at)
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
                // Fallback format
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

    class MessageDiffCallback : DiffUtil.ItemCallback<Message>() {
        override fun areItemsTheSame(oldItem: Message, newItem: Message): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Message, newItem: Message): Boolean {
            return oldItem == newItem
        }
    }
}

