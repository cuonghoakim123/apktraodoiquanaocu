package com.app.clothexchange.ui.main.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.clothexchange.data.local.PreferencesManager
import com.app.clothexchange.databinding.FragmentChatListBinding
import com.app.clothexchange.ui.chat.ChatActivity
import com.app.clothexchange.ui.chat.ConversationAdapter
import com.app.clothexchange.utils.Resource
import com.app.clothexchange.utils.showToast
import com.app.clothexchange.viewmodel.ChatViewModel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class ChatListFragment : Fragment() {

    private var _binding: FragmentChatListBinding? = null
    private val binding get() = _binding!!
    
    private val viewModel: ChatViewModel by viewModels()
    private lateinit var conversationAdapter: ConversationAdapter
    private var currentUserId: Int = 0

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentChatListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        loadCurrentUserId()
        setupRecyclerView()
        setupObservers()
        
        // Load conversations when fragment is visible
        loadConversations()
    }
    
    override fun onResume() {
        super.onResume()
        // Refresh conversations when returning from chat
        loadConversations()
    }
    
    private fun loadCurrentUserId() {
        lifecycleScope.launch {
            val preferencesManager = PreferencesManager(requireContext())
            val userIdStr = preferencesManager.userId.first()
            currentUserId = userIdStr?.toIntOrNull() ?: 0
        }
    }

    private fun setupRecyclerView() {
        conversationAdapter = ConversationAdapter(currentUserId) { conversation ->
            // Determine other user
            val otherUser = if (conversation.user1?.id == currentUserId) {
                conversation.user2
            } else {
                conversation.user1
            }
            
            // Open chat with other user
            val intent = Intent(requireContext(), ChatActivity::class.java).apply {
                putExtra("OTHER_USER_ID", otherUser?.id ?: 0)
                putExtra("OTHER_USER_NAME", otherUser?.full_name)
                putExtra("OTHER_USER_AVATAR", otherUser?.avatar_url)
            }
            startActivity(intent)
        }
        
        binding.rvConversations.apply {
            adapter = conversationAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }
    }

    private fun setupObservers() {
        viewModel.conversationsResult.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.progressBar.visibility = View.VISIBLE
                    binding.rvConversations.visibility = View.GONE
                    binding.tvPlaceholder.visibility = View.GONE
                }
                is Resource.Success -> {
                    binding.progressBar.visibility = View.GONE
                    
                    val conversations = resource.data ?: emptyList()
                    if (conversations.isEmpty()) {
                        binding.rvConversations.visibility = View.GONE
                        binding.tvPlaceholder.visibility = View.VISIBLE
                    } else {
                        binding.rvConversations.visibility = View.VISIBLE
                        binding.tvPlaceholder.visibility = View.GONE
                        conversationAdapter.submitList(conversations)
                    }
                }
                is Resource.Error -> {
                    binding.progressBar.visibility = View.GONE
                    binding.rvConversations.visibility = View.GONE
                    binding.tvPlaceholder.visibility = View.VISIBLE
                    binding.tvPlaceholder.text = "Không thể tải cuộc trò chuyện\n${resource.message}"
                    requireContext().showToast(resource.message ?: "Lỗi tải dữ liệu")
                }
            }
        }
    }
    
    private fun loadConversations() {
        if (currentUserId != 0) {
            viewModel.getConversations()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}


