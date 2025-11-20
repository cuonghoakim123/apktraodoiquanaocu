package com.app.clothexchange.ui.chat

import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.clothexchange.data.local.PreferencesManager
import com.app.clothexchange.data.model.Conversation
import com.app.clothexchange.data.model.Message
import com.app.clothexchange.databinding.ActivityChatBinding
import com.app.clothexchange.utils.Resource
import com.app.clothexchange.utils.loadImage
import com.app.clothexchange.utils.showToast
import com.app.clothexchange.viewmodel.ChatViewModel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class ChatActivity : AppCompatActivity() {

    private lateinit var binding: ActivityChatBinding
    private val viewModel: ChatViewModel by viewModels()
    private lateinit var messageAdapter: MessageAdapter
    
    private var currentUserId: Int = 0
    private var otherUserId: Int = 0
    private var conversationId: Int = 0
    private var otherUserName: String? = null
    private var otherUserAvatar: String? = null
    
    private val messages = mutableListOf<Message>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityChatBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Get data from intent
        otherUserId = intent.getIntExtra("OTHER_USER_ID", 0)
        otherUserName = intent.getStringExtra("OTHER_USER_NAME")
        otherUserAvatar = intent.getStringExtra("OTHER_USER_AVATAR")
        
        val productTitle = intent.getStringExtra("PRODUCT_TITLE")
        val productId = intent.getIntExtra("PRODUCT_ID", 0)
        
        if (otherUserId == 0) {
            showToast("Lỗi: Không tìm thấy người dùng")
            finish()
            return
        }

        loadCurrentUserId()
        setupRecyclerView()
        setupObservers()
        setupListeners()
        
        // Update UI with user info
        binding.tvUserName.text = otherUserName ?: "Người dùng"
        // Note: CircleImageView binding issue - will use placeholder for now
        // if (!otherUserAvatar.isNullOrEmpty()) {
        //     binding.ivUserAvatar.loadImage(otherUserAvatar)
        // }
        
        // Create or get conversation
        viewModel.createOrGetConversation(otherUserId)
        
        // If there's a product, send a greeting message
        if (productId != 0 && !productTitle.isNullOrEmpty()) {
            binding.etMessage.setText("Xin chào, tôi quan tâm đến sản phẩm: $productTitle")
        }
    }
    
    private fun loadCurrentUserId() {
        lifecycleScope.launch {
            val preferencesManager = PreferencesManager(this@ChatActivity)
            val userIdStr = preferencesManager.userId.first()
            currentUserId = userIdStr?.toIntOrNull() ?: 0
        }
    }

    private fun setupRecyclerView() {
        messageAdapter = MessageAdapter(currentUserId)
        binding.rvMessages.apply {
            adapter = messageAdapter
            layoutManager = LinearLayoutManager(this@ChatActivity).apply {
                stackFromEnd = true
            }
        }
    }

    private fun setupObservers() {
        viewModel.conversationResult.observe(this) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.progressBar.visibility = View.VISIBLE
                }
                is Resource.Success -> {
                    binding.progressBar.visibility = View.GONE
                    resource.data?.let { conversation ->
                        conversationId = conversation.id
                        // Load messages
                        viewModel.getMessages(conversationId)
                    }
                }
                is Resource.Error -> {
                    binding.progressBar.visibility = View.GONE
                    showToast(resource.message ?: "Không thể tạo cuộc trò chuyện")
                }
            }
        }
        
        viewModel.messagesResult.observe(this) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.progressBar.visibility = View.VISIBLE
                }
                is Resource.Success -> {
                    binding.progressBar.visibility = View.GONE
                    resource.data?.let { newMessages ->
                        messages.clear()
                        messages.addAll(newMessages)
                        messageAdapter.submitList(messages.toList())
                        
                        // Update empty state
                        binding.tvEmptyState.visibility = if (messages.isEmpty()) View.VISIBLE else View.GONE
                        binding.rvMessages.visibility = if (messages.isEmpty()) View.GONE else View.VISIBLE
                        
                        // Scroll to bottom
                        if (messages.isNotEmpty()) {
                            binding.rvMessages.scrollToPosition(messages.size - 1)
                        }
                    }
                }
                is Resource.Error -> {
                    binding.progressBar.visibility = View.GONE
                    binding.tvEmptyState.visibility = View.VISIBLE
                    binding.rvMessages.visibility = View.GONE
                }
            }
        }
        
        viewModel.sendMessageResult.observe(this) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.btnSend.isEnabled = false
                }
                is Resource.Success -> {
                    binding.btnSend.isEnabled = true
                    binding.etMessage.text?.clear()
                    
                    // Add message to list
                    resource.data?.let { newMessage ->
                        messages.add(newMessage)
                        messageAdapter.submitList(messages.toList())
                        binding.rvMessages.scrollToPosition(messages.size - 1)
                        
                        // Update empty state
                        binding.tvEmptyState.visibility = View.GONE
                        binding.rvMessages.visibility = View.VISIBLE
                    }
                }
                is Resource.Error -> {
                    binding.btnSend.isEnabled = true
                    showToast(resource.message ?: "Gửi tin nhắn thất bại")
                }
            }
        }
    }

    private fun setupListeners() {
        binding.btnBack.setOnClickListener {
            finish()
        }
        
        binding.btnSend.setOnClickListener {
            sendMessage()
        }
    }
    
    private fun sendMessage() {
        val content = binding.etMessage.text.toString().trim()
        
        if (content.isEmpty()) {
            showToast("Vui lòng nhập tin nhắn")
            return
        }
        
        if (conversationId == 0) {
            showToast("Chưa tạo được cuộc trò chuyện")
            return
        }
        
        viewModel.sendMessage(conversationId, content)
    }
}


