package com.app.clothexchange.ui.chat;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\u0012\u0010\u0019\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0014J\b\u0010\u001c\u001a\u00020\u0018H\u0002J\b\u0010\u001d\u001a\u00020\u0018H\u0002J\b\u0010\u001e\u001a\u00020\u0018H\u0002J\b\u0010\u001f\u001a\u00020\u0018H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014\u00a8\u0006 "}, d2 = {"Lcom/app/clothexchange/ui/chat/ChatActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lcom/app/clothexchange/databinding/ActivityChatBinding;", "conversationId", "", "currentUserId", "messageAdapter", "Lcom/app/clothexchange/ui/chat/MessageAdapter;", "messages", "", "Lcom/app/clothexchange/data/model/Message;", "otherUserAvatar", "", "otherUserId", "otherUserName", "viewModel", "Lcom/app/clothexchange/viewmodel/ChatViewModel;", "getViewModel", "()Lcom/app/clothexchange/viewmodel/ChatViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "loadCurrentUserId", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "sendMessage", "setupListeners", "setupObservers", "setupRecyclerView", "app_debug"})
public final class ChatActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.app.clothexchange.databinding.ActivityChatBinding binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy viewModel$delegate = null;
    private com.app.clothexchange.ui.chat.MessageAdapter messageAdapter;
    private int currentUserId = 0;
    private int otherUserId = 0;
    private int conversationId = 0;
    @org.jetbrains.annotations.Nullable()
    private java.lang.String otherUserName;
    @org.jetbrains.annotations.Nullable()
    private java.lang.String otherUserAvatar;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.app.clothexchange.data.model.Message> messages = null;
    
    public ChatActivity() {
        super();
    }
    
    private final com.app.clothexchange.viewmodel.ChatViewModel getViewModel() {
        return null;
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void loadCurrentUserId() {
    }
    
    private final void setupRecyclerView() {
    }
    
    private final void setupObservers() {
    }
    
    private final void setupListeners() {
    }
    
    private final void sendMessage() {
    }
}