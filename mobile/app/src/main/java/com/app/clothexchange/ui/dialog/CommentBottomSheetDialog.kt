package com.app.clothexchange.ui.dialog

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.clothexchange.ClothExchangeApp
import com.app.clothexchange.data.model.Comment
import com.app.clothexchange.data.model.Product
import com.app.clothexchange.databinding.DialogCommentBottomSheetBinding
import com.app.clothexchange.ui.adapter.CommentAdapter
import com.app.clothexchange.utils.Resource
import com.app.clothexchange.utils.showToast
import com.app.clothexchange.viewmodel.CommentViewModel
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class CommentBottomSheetDialog(
    private val product: Product,
    private val onCommentAdded: () -> Unit = {}
) : BottomSheetDialogFragment() {

    private var _binding: DialogCommentBottomSheetBinding? = null
    private val binding get() = _binding!!
    
    private val commentViewModel: CommentViewModel by viewModels()
    private lateinit var commentAdapter: CommentAdapter
    private var currentUserId: Int = 0

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = DialogCommentBottomSheetBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        loadCurrentUserId()
        setupRecyclerView()
        setupObservers()
        setupListeners()
        
        // Load comments
        commentViewModel.getComments(product.id)
    }

    private fun loadCurrentUserId() {
        lifecycleScope.launch {
            val preferencesManager = ClothExchangeApp.instance.preferencesManager
            val userIdStr = preferencesManager.userId.first()
            currentUserId = userIdStr?.toIntOrNull() ?: 0
        }
    }

    private fun setupRecyclerView() {
        commentAdapter = CommentAdapter(
            currentUserId = currentUserId,
            onReplyClick = { comment ->
                // Handle reply in full comment dialog
                binding.etComment.hint = "Trả lời ${comment.user?.full_name}..."
                binding.etComment.requestFocus()
            },
            onDeleteClick = { comment ->
                showDeleteCommentDialog(comment.id)
            }
        )

        binding.rvComments.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = commentAdapter
        }
    }

    private fun setupObservers() {
        commentViewModel.commentsResult.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.progressBar.visibility = View.VISIBLE
                    binding.tvNoComments.visibility = View.GONE
                }
                is Resource.Success -> {
                    binding.progressBar.visibility = View.GONE
                    resource.data?.let { comments ->
                        if (comments.isEmpty()) {
                            binding.tvNoComments.visibility = View.VISIBLE
                            commentAdapter.submitList(emptyList())
                        } else {
                            binding.tvNoComments.visibility = View.GONE
                            commentAdapter.submitList(comments)
                        }
                    }
                }
                is Resource.Error -> {
                    binding.progressBar.visibility = View.GONE
                    requireContext().showToast(resource.message ?: "Lỗi tải bình luận")
                }
            }
        }

        commentViewModel.createCommentResult.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.btnSendComment.isEnabled = false
                }
                is Resource.Success -> {
                    binding.btnSendComment.isEnabled = true
                    binding.etComment.text?.clear()
                    binding.etComment.clearFocus()
                    // Reload comments
                    commentViewModel.getComments(product.id)
                    onCommentAdded()
                    requireContext().showToast("Đã thêm bình luận")
                }
                is Resource.Error -> {
                    binding.btnSendComment.isEnabled = true
                    requireContext().showToast(resource.message ?: "Không thể thêm bình luận")
                }
            }
        }

        commentViewModel.deleteCommentResult.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Success -> {
                    // Reload comments
                    commentViewModel.getComments(product.id)
                    onCommentAdded()
                    requireContext().showToast("Đã xóa bình luận")
                }
                is Resource.Error -> {
                    requireContext().showToast(resource.message ?: "Không thể xóa bình luận")
                }
                else -> {}
            }
        }
    }

    private fun setupListeners() {
        binding.btnSendComment.setOnClickListener {
            val content = binding.etComment.text?.toString()?.trim()
            if (!content.isNullOrEmpty()) {
                commentViewModel.createComment(product.id, content, null)
            }
        }

        binding.btnClose.setOnClickListener {
            dismiss()
        }
    }

    private fun showDeleteCommentDialog(commentId: Int) {
        android.app.AlertDialog.Builder(requireContext())
            .setTitle("Xóa bình luận")
            .setMessage("Bạn có chắc muốn xóa bình luận này?")
            .setPositiveButton("Xóa") { _, _ ->
                commentViewModel.deleteComment(commentId)
            }
            .setNegativeButton("Hủy", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

