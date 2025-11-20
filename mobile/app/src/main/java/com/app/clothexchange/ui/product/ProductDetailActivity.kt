package com.app.clothexchange.ui.product

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.EditText
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.clothexchange.data.local.PreferencesManager
import com.app.clothexchange.data.model.Comment
import com.app.clothexchange.databinding.ActivityProductDetailBinding
import com.app.clothexchange.ui.adapter.CommentAdapter
import com.app.clothexchange.utils.Resource
import com.app.clothexchange.utils.formatPrice
import com.app.clothexchange.utils.loadImage
import com.app.clothexchange.utils.showToast
import com.app.clothexchange.viewmodel.ProductViewModel
import com.app.clothexchange.viewmodel.FavoriteViewModel
import com.app.clothexchange.viewmodel.CommentViewModel
import com.app.clothexchange.viewmodel.ChatViewModel
import com.app.clothexchange.data.api.Favorite
import androidx.lifecycle.Observer
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class ProductDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProductDetailBinding
    private val viewModel: ProductViewModel by viewModels()
    private val favoriteViewModel: FavoriteViewModel by viewModels()
    private val commentViewModel: CommentViewModel by viewModels()
    private val chatViewModel: ChatViewModel by viewModels()
    private lateinit var commentAdapter: CommentAdapter
    private var productId: Int = 0
    private var currentUserId: Int = 0
    private var productOwnerId: Int = 0
    private var isFavorited: Boolean = false
    private var replyingToComment: Comment? = null
    private var currentConversationId: Int? = null
    
    private val editProductLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            // Reload product data
            viewModel.getProductById(productId)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        try {
            binding = ActivityProductDetailBinding.inflate(layoutInflater)
            setContentView(binding.root)

            productId = intent?.getIntExtra("PRODUCT_ID", 0) ?: 0
            
            android.util.Log.d("ProductDetailActivity", "onCreate: productId = $productId")
            
            if (productId == 0) {
                android.util.Log.e("ProductDetailActivity", "Invalid product ID: $productId")
                showToast("Lỗi: Không tìm thấy sản phẩm")
                finish()
                return
            }

            try {
                setupObservers()
            } catch (e: Exception) {
                android.util.Log.e("ProductDetailActivity", "Error in setupObservers", e)
                e.printStackTrace()
            }
            
            try {
                setupListeners()
            } catch (e: Exception) {
                android.util.Log.e("ProductDetailActivity", "Error in setupListeners", e)
                e.printStackTrace()
            }
            
            // Load current user ID first, then load product and setup comments
            loadCurrentUserIdThenProduct()
        } catch (e: Exception) {
            android.util.Log.e("ProductDetailActivity", "Error in onCreate", e)
            e.printStackTrace()
            showToast("Lỗi khởi động ứng dụng: ${e.message}")
            finish()
        }
    }
    
    private fun loadCurrentUserIdThenProduct() {
        try {
            if (!::binding.isInitialized) {
                android.util.Log.e("ProductDetailActivity", "Binding not initialized")
                return
            }
            
            lifecycleScope.launch {
                try {
                    val preferencesManager = PreferencesManager(this@ProductDetailActivity)
                    val userIdStr = try {
                        preferencesManager.userId.first()
                    } catch (e: java.io.IOException) {
                        android.util.Log.e("ProductDetailActivity", "Error reading userId from DataStore", e)
                        null
                    } catch (e: Exception) {
                        android.util.Log.e("ProductDetailActivity", "Error reading userId", e)
                        null
                    }
                    
                    currentUserId = userIdStr?.toIntOrNull() ?: 0
                    
                    android.util.Log.d("ProductDetailActivity", "Loaded currentUserId: $currentUserId")
                    
                    // Setup comments after userId is loaded
                    try {
                        setupComments()
                    } catch (e: Exception) {
                        android.util.Log.e("ProductDetailActivity", "Error in setupComments", e)
                        e.printStackTrace()
                    }
                    
                    // Now load product after userId is loaded
                    if (productId > 0) {
                        try {
                            viewModel.getProductById(productId)
                        } catch (e: Exception) {
                            android.util.Log.e("ProductDetailActivity", "Error calling getProductById", e)
                            e.printStackTrace()
                            try {
                                this@ProductDetailActivity.showToast("Lỗi tải sản phẩm: ${e.message}")
                            } catch (ex: Exception) {
                                android.util.Log.e("ProductDetailActivity", "Error showing toast", ex)
                            }
                        }
                    } else {
                        android.util.Log.e("ProductDetailActivity", "Cannot load product: productId is 0")
                        try {
                            this@ProductDetailActivity.showToast("Lỗi: ID sản phẩm không hợp lệ")
                            finish()
                        } catch (e: Exception) {
                            android.util.Log.e("ProductDetailActivity", "Error finishing activity", e)
                            finish()
                        }
                    }
                } catch (e: Exception) {
                    android.util.Log.e("ProductDetailActivity", "Error in loadCurrentUserIdThenProduct coroutine", e)
                    e.printStackTrace()
                    try {
                        if (isFinishing.not()) {
                            this@ProductDetailActivity.showToast("Lỗi tải thông tin: ${e.message}")
                        }
                    } catch (ex: Exception) {
                        android.util.Log.e("ProductDetailActivity", "Error showing toast", ex)
                    }
                }
            }
        } catch (e: Exception) {
            android.util.Log.e("ProductDetailActivity", "Error launching coroutine", e)
            e.printStackTrace()
            try {
                if (isFinishing.not()) {
                    this@ProductDetailActivity.showToast("Lỗi khởi tạo: ${e.message}")
                }
            } catch (ex: Exception) {
                android.util.Log.e("ProductDetailActivity", "Error showing toast", ex)
            }
        }
    }

    private fun setupObservers() {
        viewModel.productDetailResult.observe(this) { resource ->
            try {
                when (resource) {
                    is Resource.Loading -> {
                        binding.progressBar?.visibility = View.VISIBLE
                        binding.scrollView?.visibility = View.GONE
                    }
                    is Resource.Success -> {
                        binding.progressBar?.visibility = View.GONE
                        binding.scrollView?.visibility = View.VISIBLE
                        
                        resource.data?.let { product ->
                            productOwnerId = product.user_id
                            
                            // Show/hide buttons based on ownership
                            val isOwner = currentUserId == productOwnerId && currentUserId != 0
                            val isLoggedIn = currentUserId != 0
                            
                            android.util.Log.d("ProductDetailActivity", "currentUserId: $currentUserId, productOwnerId: $productOwnerId, isOwner: $isOwner, isLoggedIn: $isLoggedIn")
                            
                            if (isLoggedIn) {
                                // Show/hide edit and delete buttons for owner
                                binding.layoutOwnerActions?.visibility = if (isOwner) View.VISIBLE else View.GONE
                            } else {
                                // Not logged in - hide all buttons
                                binding.layoutOwnerActions?.visibility = View.GONE
                            }
                            
                            binding.apply {
                                tvTitle?.text = product.title
                                tvDescription?.text = product.description ?: "Không có mô tả"
                                tvPrice?.text = if (product.is_exchange) {
                                    "Trao đổi"
                                } else {
                                    product.price?.formatPrice() ?: "Liên hệ"
                                }
                                tvCondition?.text = "Tình trạng: ${product.condition_status}"
                                tvSize?.text = "Size: ${product.size ?: "Chưa cập nhật"}"
                                tvBrand?.text = "Thương hiệu: ${product.brand ?: "Không rõ"}"
                                tvColor?.text = "Màu sắc: ${product.color ?: "Không rõ"}"
                                
                                // Seller info
                                tvSellerName?.text = product.user?.full_name ?: "Unknown"
                                ivSellerAvatar?.let { imageView ->
                                    imageView.loadImage(product.user?.avatar_url)
                                }
                                
                                // Load first image (in real app, use ViewPager for multiple images)
                                product.images?.firstOrNull()?.let { image ->
                                    ivProductImage?.loadImage(image.image_url)
                                }
                            }

                            // Load comments after product is loaded
                            loadComments()
                            
                            // Check favorite status and update button
                            if (currentUserId > 0) {
                                checkFavoriteStatus()
                            } else {
                                // Not logged in, default to not favorited
                                isFavorited = false
                                updateFavoriteButtonState()
                            }
                        }
                    }
                    is Resource.Error -> {
                        binding.progressBar?.visibility = View.GONE
                        showToast(resource.message ?: "Lỗi tải sản phẩm")
                    }
                }
            } catch (e: Exception) {
                android.util.Log.e("ProductDetailActivity", "Error in productDetailResult observer", e)
                e.printStackTrace()
                binding.progressBar?.visibility = View.GONE
                showToast("Lỗi khi tải sản phẩm: ${e.message}")
            }
        }
        
        viewModel.deleteProductResult.observe(this) { resource ->
            try {
                when (resource) {
                    is Resource.Loading -> {
                        binding.progressBar?.visibility = View.VISIBLE
                    }
                    is Resource.Success -> {
                        binding.progressBar?.visibility = View.GONE
                        showToast("Xóa sản phẩm thành công")
                        setResult(RESULT_OK)
                        finish()
                    }
                    is Resource.Error -> {
                        binding.progressBar?.visibility = View.GONE
                        showToast(resource.message ?: "Xóa sản phẩm thất bại")
                    }
                }
            } catch (e: Exception) {
                android.util.Log.e("ProductDetailActivity", "Error in deleteProductResult observer", e)
                e.printStackTrace()
            }
        }

        // Favorite observers
        favoriteViewModel.addFavoriteResult.observe(this) { resource ->
            try {
                when (resource) {
                    is Resource.Loading -> {
                        binding.btnFavoriteAction?.isEnabled = false
                    }
                    is Resource.Success -> {
                        binding.btnFavoriteAction?.isEnabled = true
                        isFavorited = true
                        updateFavoriteButtonState()
                        showToast("Đã thêm vào yêu thích")
                    }
                    is Resource.Error -> {
                        binding.btnFavoriteAction?.isEnabled = true
                        showToast(resource.message ?: "Thêm yêu thích thất bại")
                    }
                }
            } catch (e: Exception) {
                android.util.Log.e("ProductDetailActivity", "Error in addFavoriteResult observer", e)
                e.printStackTrace()
            }
        }

        favoriteViewModel.removeFavoriteResult.observe(this) { resource ->
            try {
                when (resource) {
                    is Resource.Loading -> {
                        binding.btnFavoriteAction?.isEnabled = false
                    }
                    is Resource.Success -> {
                        binding.btnFavoriteAction?.isEnabled = true
                        isFavorited = false
                        updateFavoriteButtonState()
                        showToast("Đã xóa khỏi yêu thích")
                    }
                    is Resource.Error -> {
                        binding.btnFavoriteAction?.isEnabled = true
                        showToast(resource.message ?: "Xóa yêu thích thất bại")
                    }
                }
            } catch (e: Exception) {
                android.util.Log.e("ProductDetailActivity", "Error in removeFavoriteResult observer", e)
                e.printStackTrace()
            }
        }

        // Setup comment observers
        setupCommentObservers()
        
        // Setup chat observers
        setupChatObservers()
    }
    
    private fun setupChatObservers() {
        try {
            // Conversation result observer
            chatViewModel.conversationResult.observe(this) { resource ->
                try {
                    when (resource) {
                        is Resource.Success -> {
                            val conversation = resource.data
                            currentConversationId = conversation?.id
                            android.util.Log.d("ProductDetailActivity", "Conversation created/retrieved: ${conversation?.id}")
                        }
                        is Resource.Error -> {
                            android.util.Log.e("ProductDetailActivity", "Error creating conversation: ${resource.message}")
                            showToast(resource.message ?: "Lỗi tạo cuộc trò chuyện")
                        }
                        else -> {
                            // Loading state
                        }
                    }
                } catch (e: Exception) {
                    android.util.Log.e("ProductDetailActivity", "Error in conversationResult observer", e)
                    e.printStackTrace()
                }
            }
            
            // Send message result observer
            chatViewModel.sendMessageResult.observe(this) { resource ->
                try {
                    when (resource) {
                        is Resource.Success -> {
                            showToast("Đã gửi tin nhắn")
                        }
                        is Resource.Error -> {
                            showToast(resource.message ?: "Gửi tin nhắn thất bại")
                        }
                        else -> {
                            // Loading state
                        }
                    }
                } catch (e: Exception) {
                    android.util.Log.e("ProductDetailActivity", "Error in sendMessageResult observer", e)
                    e.printStackTrace()
                }
            }
        } catch (e: Exception) {
            android.util.Log.e("ProductDetailActivity", "Error setting up chat observers", e)
            e.printStackTrace()
        }
    }
    
    private var conversationObserver: Observer<Resource<com.app.clothexchange.data.model.Conversation>>? = null
    
    private fun ensureConversationThenSendMessage(message: String) {
        if (productOwnerId == 0 || currentUserId == 0) {
            showToast("Không thể gửi tin nhắn")
            return
        }
        
        if (currentConversationId != null) {
            // Already have conversation, send message directly
            chatViewModel.sendMessage(currentConversationId!!, message)
        } else {
            // Remove previous observer if exists
            conversationObserver?.let {
                chatViewModel.conversationResult.removeObserver(it)
            }
            
            // Need to create/get conversation first
            chatViewModel.createOrGetConversation(productOwnerId)
            
            // Observe once to get conversation ID and send message
            conversationObserver = Observer<Resource<com.app.clothexchange.data.model.Conversation>> { resource ->
                when (resource) {
                    is Resource.Success -> {
                        val conversation = resource.data
                        currentConversationId = conversation?.id
                        if (currentConversationId != null) {
                            chatViewModel.sendMessage(currentConversationId!!, message)
                        }
                        // Remove observer after first success
                        conversationObserver?.let {
                            chatViewModel.conversationResult.removeObserver(it)
                            conversationObserver = null
                        }
                    }
                    is Resource.Error -> {
                        conversationObserver?.let {
                            chatViewModel.conversationResult.removeObserver(it)
                            conversationObserver = null
                        }
                    }
                    else -> {
                        // Loading state
                    }
                }
            }
            conversationObserver?.let {
                chatViewModel.conversationResult.observe(this, it)
            }
        }
    }

    private fun setupListeners() {
        try {
            // Grid action buttons
            binding.btnFavoriteAction?.setOnClickListener {
                toggleFavorite()
            }
            
            binding.btnCommentAction?.setOnClickListener {
                binding.layoutAddComment?.post {
                    val location = IntArray(2)
                    binding.layoutAddComment?.getLocationInWindow(location)
                    val scrollY = binding.scrollView?.scrollY ?: 0
                    val targetY = location[1] - scrollY - 150
                    binding.scrollView?.smoothScrollTo(0, targetY)
                    binding.scrollView?.postDelayed({
                        binding.etComment?.requestFocus()
                        val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
                        imm.showSoftInput(binding.etComment, InputMethodManager.SHOW_IMPLICIT)
                    }, 300)
                }
            }
            
            binding.btnContactSeller?.setOnClickListener {
                openChat()
            }
            
            // Edit and Delete buttons for owner
            binding.btnEditProduct?.setOnClickListener {
                val intent = Intent(this, EditProductActivity::class.java)
                intent.putExtra("PRODUCT_ID", productId)
                editProductLauncher.launch(intent)
            }
            
            binding.btnDeleteProduct?.setOnClickListener {
                showDeleteConfirmDialog()
            }
            
            binding.btnBack?.setOnClickListener {
                finish()
            }

            // Setup quick action listeners
            setupQuickActionListeners()
        } catch (e: Exception) {
            android.util.Log.e("ProductDetailActivity", "Error setting up listeners", e)
            e.printStackTrace()
        }
    }
    
    private fun openChat() {
        val product = viewModel.productDetailResult.value?.data
        if (product == null) {
            showToast("Vui lòng đợi tải sản phẩm")
            return
        }
        
        if (productOwnerId == 0) {
            showToast("Không tìm thấy thông tin người bán")
            return
        }
        
        // Check if user is trying to chat with themselves
        if (currentUserId == productOwnerId && currentUserId != 0) {
            showToast("Bạn không thể nhắn tin cho chính mình")
            return
        }
        
        val intent = Intent(this, com.app.clothexchange.ui.chat.ChatActivity::class.java).apply {
            putExtra("OTHER_USER_ID", productOwnerId)
            putExtra("OTHER_USER_NAME", product.user?.full_name)
            putExtra("OTHER_USER_AVATAR", product.user?.avatar_url)
            putExtra("PRODUCT_ID", productId)
            putExtra("PRODUCT_TITLE", product.title)
        }
        startActivity(intent)
    }
    
    private fun showDeleteConfirmDialog() {
        AlertDialog.Builder(this)
            .setTitle("Xác nhận xóa")
            .setMessage("Bạn có chắc chắn muốn xóa sản phẩm này?")
            .setPositiveButton("Xóa") { _, _ ->
                viewModel.deleteProduct(productId)
            }
            .setNegativeButton("Hủy", null)
            .show()
    }
    
    private fun toggleFavorite() {
        if (isFavorited) {
            favoriteViewModel.removeFavorite(productId)
        } else {
            favoriteViewModel.addFavorite(productId)
        }
    }
    
    private var favoriteStatusObserver: Observer<Resource<List<Favorite>>>? = null
    
    private fun checkFavoriteStatus() {
        try {
            // Remove previous observer if exists
            favoriteStatusObserver?.let {
                favoriteViewModel.favoritesResult.removeObserver(it)
            }
            
            favoriteViewModel.getFavorites(1)
            // Observe once for initial status check
            favoriteStatusObserver = Observer<Resource<List<Favorite>>> { resource ->
                when (resource) {
                    is Resource.Success -> {
                        val favorites = resource.data ?: emptyList()
                        isFavorited = favorites.any { it.product_id == productId }
                        updateFavoriteButtonState()
                        // Remove observer after first check
                        favoriteStatusObserver?.let {
                            favoriteViewModel.favoritesResult.removeObserver(it)
                            favoriteStatusObserver = null
                        }
                    }
                    is Resource.Error -> {
                        // Default to not favorited on error
                        isFavorited = false
                        updateFavoriteButtonState()
                        favoriteStatusObserver?.let {
                            favoriteViewModel.favoritesResult.removeObserver(it)
                            favoriteStatusObserver = null
                        }
                    }
                    else -> {
                        // Loading state, do nothing
                    }
                }
            }
            favoriteStatusObserver?.let {
                favoriteViewModel.favoritesResult.observe(this, it)
            }
        } catch (e: Exception) {
            android.util.Log.e("ProductDetailActivity", "Error checking favorite status", e)
            e.printStackTrace()
            isFavorited = false
            updateFavoriteButtonState()
        }
    }
    
    private fun updateFavoriteButtonState() {
        try {
            // Update grid favorite button icon
            // When not favorited: white heart icon with white tint
            // When favorited: red heart icon with red tint
            binding.btnFavoriteAction?.icon = getDrawable(
                if (isFavorited) {
                    com.app.clothexchange.R.drawable.ic_heart_red
                } else {
                    com.app.clothexchange.R.drawable.ic_heart
                }
            )
            binding.btnFavoriteAction?.iconTint = android.content.res.ColorStateList.valueOf(
                getColor(
                    if (isFavorited) {
                        android.R.color.holo_red_dark
                    } else {
                        android.R.color.white
                    }
                )
            )
        } catch (e: Exception) {
            android.util.Log.e("ProductDetailActivity", "Error updating favorite button state", e)
            e.printStackTrace()
        }
    }

    private fun setupComments() {
        try {
            commentAdapter = CommentAdapter(
                currentUserId = currentUserId,
                onReplyClick = { comment ->
                    try {
                        replyingToComment = comment
                        val userName = comment.user?.full_name ?: "Ẩn danh"
                        binding.etComment?.hint = "Trả lời $userName..."
                        
                        // Show reply indicator
                        binding.layoutReplyIndicator?.visibility = View.VISIBLE
                        binding.tvReplyIndicator?.text = "Đang trả lời $userName"
                        
                        // Scroll to comment input section
                        binding.layoutAddComment?.post {
                            val location = IntArray(2)
                            binding.layoutAddComment?.getLocationInWindow(location)
                            val scrollY = binding.scrollView?.scrollY ?: 0
                            val targetY = location[1] - scrollY - 150
                            binding.scrollView?.smoothScrollTo(0, targetY)
                            
                            // Focus input after scroll
                            binding.scrollView?.postDelayed({
                                binding.etComment?.requestFocus()
                                val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
                                imm.showSoftInput(binding.etComment, InputMethodManager.SHOW_IMPLICIT)
                            }, 300)
                        }
                    } catch (e: Exception) {
                        android.util.Log.e("ProductDetailActivity", "Error in onReplyClick", e)
                        e.printStackTrace()
                    }
                },
                onDeleteClick = { comment ->
                    showDeleteCommentDialog(comment.id)
                }
            )
            
            binding.rvComments?.apply {
                layoutManager = LinearLayoutManager(this@ProductDetailActivity)
                adapter = commentAdapter
            }
        } catch (e: Exception) {
            android.util.Log.e("ProductDetailActivity", "Error setting up comments", e)
            e.printStackTrace()
        }
    }

    private fun setupCommentObservers() {
        try {
            // Comments result
            commentViewModel.commentsResult.observe(this) { resource ->
                try {
                    when (resource) {
                        is Resource.Loading -> {
                            android.util.Log.d("ProductDetail", "Loading comments...")
                        }
                        is Resource.Success -> {
                            val comments = resource.data ?: emptyList()
                            android.util.Log.d("ProductDetail", "Loaded ${comments.size} comments")
                            
                            // Log replies for debugging
                            comments.forEach { comment ->
                                val repliesCount = comment.replies?.size ?: 0
                                if (repliesCount > 0) {
                                    android.util.Log.d("ProductDetail", "Comment ${comment.id} has $repliesCount replies: ${comment.replies?.map { it.id }}")
                                }
                            }
                            
                            // Cập nhật số lượng comment
                            binding.tvCommentCount?.text = "${comments.size} bình luận"
                            
                            // Luôn hiển thị RecyclerView với background trắng
                            binding.rvComments?.visibility = View.VISIBLE
                            
                            if (comments.isEmpty()) {
                                binding.tvNoComments?.visibility = View.VISIBLE
                                commentAdapter.submitList(emptyList())
                            } else {
                                binding.tvNoComments?.visibility = View.GONE
                                commentAdapter.submitList(comments)
                            }
                        }
                        is Resource.Error -> {
                            android.util.Log.e("ProductDetail", "Error loading comments: ${resource.message}")
                            showToast(resource.message ?: "Lỗi tải bình luận")
                            binding.rvComments?.visibility = View.VISIBLE
                            binding.tvNoComments?.visibility = View.VISIBLE
                        }
                    }
                } catch (e: Exception) {
                    android.util.Log.e("ProductDetailActivity", "Error in commentsResult observer", e)
                    e.printStackTrace()
                }
            }

            // Create comment result
            commentViewModel.createCommentResult.observe(this) { resource ->
                try {
                    when (resource) {
                        is Resource.Loading -> {
                            binding.btnSendComment?.isEnabled = false
                        }
                        is Resource.Success -> {
                            binding.btnSendComment?.isEnabled = true
                            binding.etComment?.setText("")
                            
                            // Reset reply state
                            cancelReply()
                            
                            // Refresh comments
                            commentViewModel.getComments(productId)
                            showToast("Đã thêm bình luận")
                        }
                        is Resource.Error -> {
                            binding.btnSendComment?.isEnabled = true
                            showToast(resource.message ?: "Lỗi thêm bình luận")
                        }
                    }
                } catch (e: Exception) {
                    android.util.Log.e("ProductDetailActivity", "Error in createCommentResult observer", e)
                    e.printStackTrace()
                }
            }

            // Delete comment result
            commentViewModel.deleteCommentResult.observe(this) { resource ->
                try {
                    when (resource) {
                        is Resource.Loading -> {
                            // Can show loading state
                        }
                        is Resource.Success -> {
                            showToast("Đã xóa bình luận")
                            // Refresh comments
                            commentViewModel.getComments(productId)
                        }
                        is Resource.Error -> {
                            showToast(resource.message ?: "Lỗi xóa bình luận")
                        }
                    }
                } catch (e: Exception) {
                    android.util.Log.e("ProductDetailActivity", "Error in deleteCommentResult observer", e)
                    e.printStackTrace()
                }
            }
        } catch (e: Exception) {
            android.util.Log.e("ProductDetailActivity", "Error setting up comment observers", e)
            e.printStackTrace()
        }
    }

    private fun setupQuickActionListeners() {
        try {
            // Quick comment chips
            binding.chipAskAvailable?.setOnClickListener {
                if (currentUserId == 0) {
                    showToast("Vui lòng đăng nhập để bình luận")
                    return@setOnClickListener
                }
                binding.etComment?.setText("Sản phẩm này còn không bạn?")
            }

            binding.chipAskPrice?.setOnClickListener {
                if (currentUserId == 0) {
                    showToast("Vui lòng đăng nhập để bình luận")
                    return@setOnClickListener
                }
                binding.etComment?.setText("Giá này có thương lượng được không?")
            }

            binding.chipAskCondition?.setOnClickListener {
                if (currentUserId == 0) {
                    showToast("Vui lòng đăng nhập để bình luận")
                    return@setOnClickListener
                }
                binding.etComment?.setText("Cho mình hỏi tình trạng thế nào ạ?")
            }

            binding.chipAskMeet?.setOnClickListener {
                if (currentUserId == 0) {
                    showToast("Vui lòng đăng nhập để bình luận")
                    return@setOnClickListener
                }
                binding.etComment?.setText("Mình có thể đến xem hàng trực tiếp được không?")
            }

            // Action buttons
            binding.btnAskPrice?.setOnClickListener {
                if (currentUserId == 0) {
                    showToast("Vui lòng đăng nhập để sử dụng tính năng này")
                    return@setOnClickListener
                }
                showAskPriceDialog()
            }

            binding.btnDealPrice?.setOnClickListener {
                if (currentUserId == 0) {
                    showToast("Vui lòng đăng nhập để sử dụng tính năng này")
                    return@setOnClickListener
                }
                showDealPriceDialog()
            }

            binding.btnScheduleMeeting?.setOnClickListener {
                if (currentUserId == 0) {
                    showToast("Vui lòng đăng nhập để sử dụng tính năng này")
                    return@setOnClickListener
                }
                showScheduleMeetingDialog()
            }

            binding.btnSendComment?.setOnClickListener {
                if (currentUserId == 0) {
                    showToast("Vui lòng đăng nhập để bình luận")
                    return@setOnClickListener
                }

                val content = binding.etComment?.text?.toString()?.trim() ?: ""
                if (content.isNotEmpty()) {
                    commentViewModel.createComment(
                        productId = productId,
                        content = content,
                        parentId = replyingToComment?.id
                    )
                } else {
                    showToast("Vui lòng nhập nội dung bình luận")
                }
            }
            
            // Cancel reply button
            binding.btnCancelReply?.setOnClickListener {
                cancelReply()
            }
        } catch (e: Exception) {
            android.util.Log.e("ProductDetailActivity", "Error in setupQuickActionListeners", e)
            e.printStackTrace()
        }
    }

    private fun showAskPriceDialog() {
        val editText = EditText(this)
        editText.hint = "Nhập câu hỏi về giá (VD: Sản phẩm này giá bao nhiêu?)"
        
        AlertDialog.Builder(this)
            .setTitle("Hỏi giá")
            .setMessage("Bạn muốn hỏi gì về giá?")
            .setView(editText)
            .setPositiveButton("Gửi") { _, _ ->
                val question = editText.text.toString().trim()
                if (question.isNotEmpty()) {
                    ensureConversationThenSendMessage(question)
                } else {
                    ensureConversationThenSendMessage("Sản phẩm này giá bao nhiêu?")
                }
            }
            .setNegativeButton("Hủy", null)
            .show()
    }
    
    private fun showDealPriceDialog() {
        val editText = EditText(this)
        editText.hint = "Nhập giá mong muốn (VD: 500,000đ)"
        
        AlertDialog.Builder(this)
            .setTitle("Deal giá")
            .setMessage("Bạn muốn đề xuất giá nào?")
            .setView(editText)
            .setPositiveButton("Gửi") { _, _ ->
                val proposedPrice = editText.text.toString().trim()
                if (proposedPrice.isNotEmpty()) {
                    ensureConversationThenSendMessage("Tôi muốn deal giá: $proposedPrice")
                } else {
                    showToast("Vui lòng nhập giá")
                }
            }
            .setNegativeButton("Hủy", null)
            .show()
    }
    
    private fun showScheduleMeetingDialog() {
        val editText = EditText(this)
        editText.hint = "Nhập thời gian và địa điểm hẹn mua (VD: Hẹn mua vào 14h ngày mai tại ...)"
        
        AlertDialog.Builder(this)
            .setTitle("Hẹn mua")
            .setMessage("Bạn muốn hẹn mua khi nào?")
            .setView(editText)
            .setPositiveButton("Gửi") { _, _ ->
                val schedule = editText.text.toString().trim()
                if (schedule.isNotEmpty()) {
                    ensureConversationThenSendMessage("Hẹn mua: $schedule")
                } else {
                    ensureConversationThenSendMessage("Tôi muốn hẹn mua sản phẩm này, bạn rảnh khi nào?")
                }
            }
            .setNegativeButton("Hủy", null)
            .show()
    }

    private fun showDeleteCommentDialog(commentId: Int) {
        AlertDialog.Builder(this)
            .setTitle("Xóa bình luận")
            .setMessage("Bạn có chắc chắn muốn xóa bình luận này?")
            .setPositiveButton("Xóa") { _, _ ->
                commentViewModel.deleteComment(commentId)
            }
            .setNegativeButton("Hủy", null)
            .show()
    }

    private fun cancelReply() {
        try {
            replyingToComment = null
            binding.etComment?.hint = "Viết câu hỏi hoặc bình luận..."
            binding.layoutReplyIndicator?.visibility = View.GONE
            binding.etComment?.clearFocus()
            
            // Hide keyboard
            val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            imm.hideSoftInputFromWindow(binding.etComment?.windowToken, 0)
        } catch (e: Exception) {
            android.util.Log.e("ProductDetailActivity", "Error canceling reply", e)
            e.printStackTrace()
        }
    }
    
    private fun loadComments() {
        if (productId > 0) {
            android.util.Log.d("ProductDetail", "Loading comments for product $productId")
            commentViewModel.getComments(productId)
        } else {
            android.util.Log.e("ProductDetail", "Invalid productId: $productId")
        }
    }
}


