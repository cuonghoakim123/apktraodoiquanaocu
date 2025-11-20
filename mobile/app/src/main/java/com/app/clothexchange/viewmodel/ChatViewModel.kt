package com.app.clothexchange.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.clothexchange.data.model.Conversation
import com.app.clothexchange.data.model.Message
import com.app.clothexchange.data.repository.ChatRepository
import com.app.clothexchange.utils.Resource
import kotlinx.coroutines.launch

class ChatViewModel : ViewModel() {

    private val repository = ChatRepository()

    private val _conversationResult = MutableLiveData<Resource<Conversation>>()
    val conversationResult: LiveData<Resource<Conversation>> = _conversationResult

    private val _messagesResult = MutableLiveData<Resource<List<Message>>>()
    val messagesResult: LiveData<Resource<List<Message>>> = _messagesResult

    private val _sendMessageResult = MutableLiveData<Resource<Message>>()
    val sendMessageResult: LiveData<Resource<Message>> = _sendMessageResult

    private val _conversationsResult = MutableLiveData<Resource<List<Conversation>>>()
    val conversationsResult: LiveData<Resource<List<Conversation>>> = _conversationsResult

    fun getConversations() {
        viewModelScope.launch {
            _conversationsResult.postValue(Resource.Loading())
            try {
                val response = repository.getConversations()
                if (response.isSuccessful && response.body()?.success == true) {
                    response.body()?.data?.let {
                        _conversationsResult.postValue(Resource.Success(it))
                    } ?: _conversationsResult.postValue(Resource.Error("Không có dữ liệu"))
                } else {
                    val errorMsg = response.body()?.message ?: "Không thể tải cuộc trò chuyện"
                    _conversationsResult.postValue(Resource.Error(errorMsg))
                }
            } catch (e: Exception) {
                _conversationsResult.postValue(Resource.Error(e.message ?: "Lỗi kết nối"))
            }
        }
    }

    fun createOrGetConversation(otherUserId: Int) {
        viewModelScope.launch {
            _conversationResult.postValue(Resource.Loading())
            try {
                val response = repository.createOrGetConversation(otherUserId)
                if (response.isSuccessful && response.body()?.success == true) {
                    response.body()?.data?.let {
                        _conversationResult.postValue(Resource.Success(it))
                    } ?: _conversationResult.postValue(Resource.Error("Không có dữ liệu"))
                } else {
                    val errorMsg = response.body()?.message ?: "Không thể tạo cuộc trò chuyện"
                    _conversationResult.postValue(Resource.Error(errorMsg))
                }
            } catch (e: Exception) {
                _conversationResult.postValue(Resource.Error(e.message ?: "Lỗi kết nối"))
            }
        }
    }

    fun getMessages(conversationId: Int, page: Int = 1) {
        viewModelScope.launch {
            _messagesResult.postValue(Resource.Loading())
            try {
                val response = repository.getMessages(conversationId, page)
                if (response.isSuccessful && response.body()?.success == true) {
                    response.body()?.data?.messages?.let { messagesList ->
                        _messagesResult.postValue(Resource.Success(messagesList))
                    } ?: _messagesResult.postValue(Resource.Error("Không có dữ liệu"))
                } else {
                    val errorMsg = response.body()?.message ?: "Không thể tải tin nhắn"
                    _messagesResult.postValue(Resource.Error(errorMsg))
                }
            } catch (e: Exception) {
                _messagesResult.postValue(Resource.Error(e.message ?: "Lỗi kết nối"))
            }
        }
    }

    fun sendMessage(conversationId: Int, content: String) {
        viewModelScope.launch {
            _sendMessageResult.postValue(Resource.Loading())
            try {
                val response = repository.sendMessage(conversationId, content)
                if (response.isSuccessful && response.body()?.success == true) {
                    response.body()?.data?.let {
                        _sendMessageResult.postValue(Resource.Success(it))
                    } ?: _sendMessageResult.postValue(Resource.Error("Không có dữ liệu"))
                } else {
                    val errorMsg = response.body()?.message ?: "Gửi tin nhắn thất bại"
                    _sendMessageResult.postValue(Resource.Error(errorMsg))
                }
            } catch (e: Exception) {
                _sendMessageResult.postValue(Resource.Error(e.message ?: "Lỗi kết nối"))
            }
        }
    }
}

