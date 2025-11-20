package com.app.clothexchange.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0017J\'\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0017\u00a2\u0006\u0002\u0010\u001cJ\u0016\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001aJ\u000e\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010 \u001a\u00020\n2\u0006\u0010!\u001a\u00020\u0017J\"\u0010\"\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010#\u001a\u00020\u00172\b\b\u0002\u0010$\u001a\u00020\u0017R \u0010\u0003\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R#\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00050\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u001d\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00050\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006%"}, d2 = {"Lcom/app/clothexchange/viewmodel/CommentViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "_commentsResult", "Landroidx/lifecycle/MutableLiveData;", "Lcom/app/clothexchange/utils/Resource;", "", "Lcom/app/clothexchange/data/model/Comment;", "_createCommentResult", "_deleteCommentResult", "", "commentsResult", "Landroidx/lifecycle/LiveData;", "getCommentsResult", "()Landroidx/lifecycle/LiveData;", "createCommentResult", "getCreateCommentResult", "deleteCommentResult", "getDeleteCommentResult", "repository", "Lcom/app/clothexchange/data/repository/CommentRepository;", "createAskPriceComment", "productId", "", "createComment", "content", "", "parentId", "(ILjava/lang/String;Ljava/lang/Integer;)V", "createDealPriceComment", "proposedPrice", "createScheduleMeetingComment", "deleteComment", "commentId", "getComments", "page", "limit", "app_debug"})
public final class CommentViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.app.clothexchange.data.repository.CommentRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.app.clothexchange.utils.Resource<java.util.List<com.app.clothexchange.data.model.Comment>>> _commentsResult = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.app.clothexchange.utils.Resource<java.util.List<com.app.clothexchange.data.model.Comment>>> commentsResult = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.app.clothexchange.utils.Resource<com.app.clothexchange.data.model.Comment>> _createCommentResult = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.app.clothexchange.utils.Resource<com.app.clothexchange.data.model.Comment>> createCommentResult = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.app.clothexchange.utils.Resource<kotlin.Unit>> _deleteCommentResult = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.app.clothexchange.utils.Resource<kotlin.Unit>> deleteCommentResult = null;
    
    public CommentViewModel() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.app.clothexchange.utils.Resource<java.util.List<com.app.clothexchange.data.model.Comment>>> getCommentsResult() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.app.clothexchange.utils.Resource<com.app.clothexchange.data.model.Comment>> getCreateCommentResult() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.app.clothexchange.utils.Resource<kotlin.Unit>> getDeleteCommentResult() {
        return null;
    }
    
    public final void getComments(int productId, int page, int limit) {
    }
    
    public final void createComment(int productId, @org.jetbrains.annotations.NotNull()
    java.lang.String content, @org.jetbrains.annotations.Nullable()
    java.lang.Integer parentId) {
    }
    
    public final void deleteComment(int commentId) {
    }
    
    public final void createAskPriceComment(int productId) {
    }
    
    public final void createDealPriceComment(int productId, @org.jetbrains.annotations.NotNull()
    java.lang.String proposedPrice) {
    }
    
    public final void createScheduleMeetingComment(int productId) {
    }
}