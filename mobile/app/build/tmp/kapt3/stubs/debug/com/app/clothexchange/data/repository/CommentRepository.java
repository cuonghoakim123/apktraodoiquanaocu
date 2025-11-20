package com.app.clothexchange.data.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J*\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\rJ\"\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00070\u00062\u0006\u0010\u0010\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u0011J6\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00130\u00062\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u0014\u001a\u00020\n2\b\b\u0002\u0010\u0015\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2 = {"Lcom/app/clothexchange/data/repository/CommentRepository;", "", "()V", "apiService", "Lcom/app/clothexchange/data/api/ApiService;", "createComment", "Lretrofit2/Response;", "Lcom/app/clothexchange/data/model/ApiResponse;", "Lcom/app/clothexchange/data/model/Comment;", "productId", "", "body", "Lcom/app/clothexchange/data/model/CreateCommentRequest;", "(ILcom/app/clothexchange/data/model/CreateCommentRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteComment", "", "commentId", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getComments", "Lcom/app/clothexchange/data/model/PaginatedResponse;", "page", "limit", "(IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class CommentRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.app.clothexchange.data.api.ApiService apiService = null;
    
    public CommentRepository() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getComments(int productId, int page, int limit, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.app.clothexchange.data.model.PaginatedResponse<com.app.clothexchange.data.model.Comment>>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object createComment(int productId, @org.jetbrains.annotations.NotNull()
    com.app.clothexchange.data.model.CreateCommentRequest body, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.app.clothexchange.data.model.ApiResponse<com.app.clothexchange.data.model.Comment>>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteComment(int commentId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.app.clothexchange.data.model.ApiResponse<kotlin.Unit>>> $completion) {
        return null;
    }
}