package com.app.clothexchange.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.clothexchange.data.model.Comment
import com.app.clothexchange.data.model.CreateCommentRequest
import com.app.clothexchange.data.repository.CommentRepository
import com.app.clothexchange.utils.Resource
import kotlinx.coroutines.launch

class CommentViewModel : ViewModel() {

    private val repository = CommentRepository()

    private val _commentsResult = MutableLiveData<Resource<List<Comment>>>()
    val commentsResult: LiveData<Resource<List<Comment>>> = _commentsResult

    private val _createCommentResult = MutableLiveData<Resource<Comment>>()
    val createCommentResult: LiveData<Resource<Comment>> = _createCommentResult

    private val _deleteCommentResult = MutableLiveData<Resource<Unit>>()
    val deleteCommentResult: LiveData<Resource<Unit>> = _deleteCommentResult

    fun getComments(productId: Int, page: Int = 1, limit: Int = 20) {
        viewModelScope.launch {
            _commentsResult.postValue(Resource.Loading())
            try {
                val response = repository.getComments(productId, page, limit)
                if (response.isSuccessful && response.body()?.success == true) {
                    response.body()?.data?.comments?.let { comments ->
                        _commentsResult.postValue(Resource.Success(comments))
                    } ?: _commentsResult.postValue(Resource.Error("Không có dữ liệu"))
                } else {
                    val errorMsg = response.body()?.message ?: "Không thể tải bình luận"
                    _commentsResult.postValue(Resource.Error(errorMsg))
                }
            } catch (e: Exception) {
                _commentsResult.postValue(Resource.Error(e.message ?: "Lỗi kết nối"))
            }
        }
    }

    fun createComment(productId: Int, content: String, parentId: Int? = null) {
        if (content.isBlank()) {
            _createCommentResult.postValue(Resource.Error("Vui lòng nhập nội dung bình luận"))
            return
        }

        viewModelScope.launch {
            _createCommentResult.postValue(Resource.Loading())
            try {
                val body = CreateCommentRequest(
                    content = content,
                    parent_id = parentId
                )
                val response = repository.createComment(productId, body)
                if (response.isSuccessful && response.body()?.success == true) {
                    response.body()?.data?.let { comment ->
                        _createCommentResult.postValue(Resource.Success(comment))
                    } ?: _createCommentResult.postValue(Resource.Error("Không có dữ liệu"))
                } else {
                    val errorMsg = response.body()?.message ?: "Không thể thêm bình luận"
                    _createCommentResult.postValue(Resource.Error(errorMsg))
                }
            } catch (e: Exception) {
                _createCommentResult.postValue(Resource.Error(e.message ?: "Lỗi kết nối"))
            }
        }
    }

    fun deleteComment(commentId: Int) {
        viewModelScope.launch {
            _deleteCommentResult.postValue(Resource.Loading())
            try {
                val response = repository.deleteComment(commentId)
                if (response.isSuccessful && response.body()?.success == true) {
                    _deleteCommentResult.postValue(Resource.Success(Unit))
                } else {
                    val errorMsg = response.body()?.message ?: "Không thể xóa bình luận"
                    _deleteCommentResult.postValue(Resource.Error(errorMsg))
                }
            } catch (e: Exception) {
                _deleteCommentResult.postValue(Resource.Error(e.message ?: "Lỗi kết nối"))
            }
        }
    }

    // Prepare a quick comment template for ask price
    fun createAskPriceComment(productId: Int) {
        createComment(productId, "Cho em hỏi giá sản phẩm này ạ?")
    }

    // Prepare a quick comment template for deal price
    fun createDealPriceComment(productId: Int, proposedPrice: String) {
        createComment(productId, "Em có thể deal giá $proposedPrice được không ạ?")
    }

    // Prepare a quick comment template for schedule meeting
    fun createScheduleMeetingComment(productId: Int) {
        createComment(productId, "Em có thể hẹn gặp trực tiếp để xem sản phẩm được không ạ?")
    }
}
