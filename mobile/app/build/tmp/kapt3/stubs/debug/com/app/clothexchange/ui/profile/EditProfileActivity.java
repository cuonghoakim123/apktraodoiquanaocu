package com.app.clothexchange.ui.profile;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\u0012\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0014J\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0018\u001a\u00020\u000bH\u0082@\u00a2\u0006\u0002\u0010\u0019J\b\u0010\u001a\u001a\u00020\u0013H\u0002J\b\u0010\u001b\u001a\u00020\u0013H\u0002J\b\u0010\u001c\u001a\u00020\u0013H\u0002J\b\u0010\u001d\u001a\u00020\u0013H\u0002J\b\u0010\u001e\u001a\u00020\u0013H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082.\u00a2\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u001f"}, d2 = {"Lcom/app/clothexchange/ui/profile/EditProfileActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "avatarFile", "Ljava/io/File;", "binding", "Lcom/app/clothexchange/databinding/ActivityEditProfileBinding;", "imagePickerLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "selectedAvatarUri", "Landroid/net/Uri;", "viewModel", "Lcom/app/clothexchange/viewmodel/AuthViewModel;", "getViewModel", "()Lcom/app/clothexchange/viewmodel/AuthViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "cleanupAvatarFile", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "processAvatarImage", "uri", "(Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveProfile", "setupImagePickerLauncher", "setupListeners", "setupObservers", "setupToolbar", "app_debug"})
public final class EditProfileActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.app.clothexchange.databinding.ActivityEditProfileBinding binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy viewModel$delegate = null;
    @org.jetbrains.annotations.Nullable()
    private android.net.Uri selectedAvatarUri;
    @org.jetbrains.annotations.Nullable()
    private java.io.File avatarFile;
    private androidx.activity.result.ActivityResultLauncher<android.content.Intent> imagePickerLauncher;
    
    public EditProfileActivity() {
        super();
    }
    
    private final com.app.clothexchange.viewmodel.AuthViewModel getViewModel() {
        return null;
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void setupImagePickerLauncher() {
    }
    
    private final void setupToolbar() {
    }
    
    private final void setupObservers() {
    }
    
    private final void cleanupAvatarFile() {
    }
    
    private final void setupListeners() {
    }
    
    private final void saveProfile() {
    }
    
    private final java.lang.Object processAvatarImage(android.net.Uri uri, kotlin.coroutines.Continuation<? super java.io.File> $completion) {
        return null;
    }
}