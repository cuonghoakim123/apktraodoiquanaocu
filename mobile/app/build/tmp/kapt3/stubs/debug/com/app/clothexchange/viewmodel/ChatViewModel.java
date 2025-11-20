package com.app.clothexchange.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bJ\u0006\u0010\u001c\u001a\u00020\u0019J\u0018\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001b2\b\b\u0002\u0010\u001f\u001a\u00020\u001bJ\u0016\u0010 \u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\"R\u001a\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\b0\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\b0\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR#\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\b0\u00050\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR#\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\b0\u00050\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00050\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f\u00a8\u0006#"}, d2 = {"Lcom/app/clothexchange/viewmodel/ChatViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "_conversationResult", "Landroidx/lifecycle/MutableLiveData;", "Lcom/app/clothexchange/utils/Resource;", "Lcom/app/clothexchange/data/model/Conversation;", "_conversationsResult", "", "_messagesResult", "Lcom/app/clothexchange/data/model/Message;", "_sendMessageResult", "conversationResult", "Landroidx/lifecycle/LiveData;", "getConversationResult", "()Landroidx/lifecycle/LiveData;", "conversationsResult", "getConversationsResult", "messagesResult", "getMessagesResult", "repository", "Lcom/app/clothexchange/data/repository/ChatRepository;", "sendMessageResult", "getSendMessageResult", "createOrGetConversation", "", "otherUserId", "", "getConversations", "getMessages", "conversationId", "page", "sendMessage", "content", "", "app_debug"})
public final class ChatViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.app.clothexchange.data.repository.ChatRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.app.clothexchange.utils.Resource<com.app.clothexchange.data.model.Conversation>> _conversationResult = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.app.clothexchange.utils.Resource<com.app.clothexchange.data.model.Conversation>> conversationResult = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.app.clothexchange.utils.Resource<java.util.List<com.app.clothexchange.data.model.Message>>> _messagesResult = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.app.clothexchange.utils.Resource<java.util.List<com.app.clothexchange.data.model.Message>>> messagesResult = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.app.clothexchange.utils.Resource<com.app.clothexchange.data.model.Message>> _sendMessageResult = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.app.clothexchange.utils.Resource<com.app.clothexchange.data.model.Message>> sendMessageResult = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.app.clothexchange.utils.Resource<java.util.List<com.app.clothexchange.data.model.Conversation>>> _conversationsResult = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.app.clothexchange.utils.Resource<java.util.List<com.app.clothexchange.data.model.Conversation>>> conversationsResult = null;
    
    public ChatViewModel() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.app.clothexchange.utils.Resource<com.app.clothexchange.data.model.Conversation>> getConversationResult() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.app.clothexchange.utils.Resource<java.util.List<com.app.clothexchange.data.model.Message>>> getMessagesResult() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.app.clothexchange.utils.Resource<com.app.clothexchange.data.model.Message>> getSendMessageResult() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.app.clothexchange.utils.Resource<java.util.List<com.app.clothexchange.data.model.Conversation>>> getConversationsResult() {
        return null;
    }
    
    public final void getConversations() {
    }
    
    public final void createOrGetConversation(int otherUserId) {
    }
    
    public final void getMessages(int conversationId, int page) {
    }
    
    public final void sendMessage(int conversationId, @org.jetbrains.annotations.NotNull()
    java.lang.String content) {
    }
}