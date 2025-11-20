package com.app.clothexchange.ui.profile

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.view.View
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.app.clothexchange.databinding.ActivityEditProfileBinding
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import com.app.clothexchange.utils.ImageUtils
import com.app.clothexchange.utils.Resource
import com.app.clothexchange.utils.loadImage
import com.app.clothexchange.utils.showToast
import com.app.clothexchange.viewmodel.AuthViewModel
import com.bumptech.glide.Glide
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream

class EditProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEditProfileBinding
    private val viewModel: AuthViewModel by viewModels()
    private var selectedAvatarUri: Uri? = null
    private var avatarFile: File? = null
    private lateinit var imagePickerLauncher: androidx.activity.result.ActivityResultLauncher<Intent>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        try {
            binding = ActivityEditProfileBinding.inflate(layoutInflater)
            setContentView(binding.root)

            setupImagePickerLauncher()
            setupToolbar()
            setupObservers()
            setupListeners()

            // Load current profile
            viewModel.getProfile()
        } catch (e: Exception) {
            android.util.Log.e("EditProfileActivity", "Error in onCreate: ${e.message}", e)
            showToast("Lỗi khởi tạo màn hình: ${e.message}")
            finish()
        }
    }

    private fun setupImagePickerLauncher() {
        imagePickerLauncher = registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ) { result ->
            if (result.resultCode == RESULT_OK && result.data != null) {
                selectedAvatarUri = result.data?.data
                selectedAvatarUri?.let { uri ->
                    try {
                        // Show progress while processing image
                        binding.progressBar.visibility = View.VISIBLE
                        
                        // Display selected image immediately
                        Glide.with(this)
                            .load(uri)
                            .circleCrop()
                            .into(binding.ivAvatar)
                        
                        // Process and compress image in background
                        lifecycleScope.launch {
                            try {
                                // Compress and resize image (max 800x800, max 512KB)
                                avatarFile = processAvatarImage(uri)
                                
                                withContext(Dispatchers.Main) {
                                    binding.progressBar.visibility = View.GONE
                                    
                                    if (avatarFile != null && avatarFile!!.exists()) {
                                        val fileSizeKB = avatarFile!!.length() / 1024
                                        android.util.Log.d("EditProfileActivity", "Avatar processed successfully: ${avatarFile!!.absolutePath}, size: ${fileSizeKB}KB")
                                        showToast("Ảnh đã được xử lý thành công (${fileSizeKB}KB)")
                                    } else {
                                        android.util.Log.e("EditProfileActivity", "Failed to process avatar image")
                                        showToast("Không thể xử lý ảnh. Vui lòng thử lại.")
                                    }
                                }
                            } catch (e: Exception) {
                                android.util.Log.e("EditProfileActivity", "Error processing image: ${e.message}", e)
                                withContext(Dispatchers.Main) {
                                    binding.progressBar.visibility = View.GONE
                                    showToast("Lỗi xử lý ảnh: ${e.message}")
                                }
                            }
                        }
                    } catch (e: Exception) {
                        android.util.Log.e("EditProfileActivity", "Error loading image: ${e.message}", e)
                        binding.progressBar.visibility = View.GONE
                        showToast("Lỗi tải ảnh: ${e.message}")
                    }
                }
            }
        }
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }

    private fun setupObservers() {
        // Get profile observer
        viewModel.profileResult.observe(this) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.progressBar.visibility = View.VISIBLE
                }
                is Resource.Success -> {
                    binding.progressBar.visibility = View.GONE
                    resource.data?.let { user ->
                        binding.etFullName.setText(user.full_name)
                        binding.etEmail.setText(user.email ?: "")
                        binding.etPhone.setText(user.phone ?: "")
                        binding.etAddress.setText(user.address ?: "")
                        binding.etBio.setText(user.bio ?: "")
                        binding.ivAvatar.loadImage(user.avatar_url)
                    }
                }
                is Resource.Error -> {
                    binding.progressBar.visibility = View.GONE
                    showToast(resource.message ?: "Lỗi tải profile")
                }
            }
        }

        // Update profile observer
        viewModel.updateProfileResult.observe(this) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.progressBar.visibility = View.VISIBLE
                    binding.btnSave.isEnabled = false
                    binding.btnSave.text = "Đang lưu..."
                }
                is Resource.Success -> {
                    binding.progressBar.visibility = View.GONE
                    binding.btnSave.isEnabled = true
                    binding.btnSave.text = "Lưu thay đổi"
                    
                    // Clean up temporary avatar file after successful upload
                    cleanupAvatarFile()
                    
                    showToast("Cập nhật profile thành công!")
                    setResult(RESULT_OK)
                    finish()
                }
                is Resource.Error -> {
                    binding.progressBar.visibility = View.GONE
                    binding.btnSave.isEnabled = true
                    binding.btnSave.text = "Lưu thay đổi"
                    
                    val errorMessage = resource.message ?: "Cập nhật thất bại"
                    android.util.Log.e("EditProfileActivity", "Update profile error: $errorMessage")
                    
                    // Check if avatar file exists when there's an error
                    avatarFile?.let { file ->
                        android.util.Log.e("EditProfileActivity", "Avatar file info - exists: ${file.exists()}, size: ${file.length()} bytes, path: ${file.absolutePath}")
                    }
                    
                    showToast(errorMessage)
                }
            }
        }
    }

    private fun cleanupAvatarFile() {
        avatarFile?.let { file ->
            try {
                val fileExists = file.exists()
                if (fileExists) {
                    file.delete()
                    android.util.Log.d("EditProfileActivity", "Cleaned up temporary avatar file: ${file.absolutePath}")
                } else {
                    android.util.Log.d("EditProfileActivity", "File does not exist: ${file.absolutePath}")
                }
            } catch (e: Exception) {
                android.util.Log.e("EditProfileActivity", "Error deleting temporary file", e)
            }
        }
        avatarFile = null
        selectedAvatarUri = null
    }

    private fun setupListeners() {
        binding.btnChangeAvatar.setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
            imagePickerLauncher.launch(intent)
        }

        binding.btnSave.setOnClickListener {
            saveProfile()
        }
    }

    private fun saveProfile() {
        val fullName = binding.etFullName.text.toString().trim()
        val email = binding.etEmail.text.toString().trim()
        val phone = binding.etPhone.text.toString().trim()
        val address = binding.etAddress.text.toString().trim()
        val bio = binding.etBio.text.toString().trim()

        if (fullName.isEmpty()) {
            showToast("Vui lòng nhập họ và tên")
            return
        }

        android.util.Log.d("EditProfileActivity", "Saving profile - avatarFile: ${avatarFile?.absolutePath}")

        // Make sure we use the processed avatar file
        val finalAvatarFile = avatarFile

        viewModel.updateProfile(
            fullName = fullName,
            email = email.takeIf { it.isNotEmpty() },
            phone = phone.takeIf { it.isNotEmpty() },
            address = address.takeIf { it.isNotEmpty() },
            bio = bio.takeIf { it.isNotEmpty() },
            avatarFile = finalAvatarFile
        )
    }

    private suspend fun processAvatarImage(uri: Uri): File? = withContext(Dispatchers.IO) {
        try {
            android.util.Log.d("EditProfileActivity", "Starting to process avatar image from URI: $uri")
            
            // Read bitmap from URI
            val inputStream = contentResolver.openInputStream(uri)
            if (inputStream == null) {
                android.util.Log.e("EditProfileActivity", "Cannot open input stream from URI")
                return@withContext null
            }
            
            val originalBitmap = BitmapFactory.decodeStream(inputStream)
            inputStream.close()
            
            if (originalBitmap == null) {
                android.util.Log.e("EditProfileActivity", "Failed to decode bitmap from URI")
                return@withContext null
            }
            
            android.util.Log.d("EditProfileActivity", "Original bitmap size: ${originalBitmap.width}x${originalBitmap.height}")
            
            // Resize bitmap if too large (max 800x800)
            val maxSize = 800
            val resizedBitmap = if (originalBitmap.width > maxSize || originalBitmap.height > maxSize) {
                android.util.Log.d("EditProfileActivity", "Resizing bitmap from ${originalBitmap.width}x${originalBitmap.height}")
                ImageUtils.resizeBitmap(originalBitmap, maxSize, maxSize)
            } else {
                originalBitmap
            }
            
            // Create output file with proper extension
            val timestamp = System.currentTimeMillis()
            val outputFile = File(cacheDir, "avatar_$timestamp.jpg")
            
            // Compress bitmap to file (target max 512KB)
            var quality = 85
            var fileSizeKB = 0
            do {
                val fos = FileOutputStream(outputFile)
                resizedBitmap.compress(Bitmap.CompressFormat.JPEG, quality, fos)
                fos.close()
                
                fileSizeKB = (outputFile.length() / 1024).toInt()
                android.util.Log.d("EditProfileActivity", "Compressed with quality $quality: ${fileSizeKB}KB")
                
                if (fileSizeKB > 512 && quality > 20) {
                    quality -= 10
                } else {
                    break
                }
            } while (fileSizeKB > 512 && quality > 20)
            
            android.util.Log.d("EditProfileActivity", "Final compressed image: ${outputFile.absolutePath}, size: ${fileSizeKB}KB")
            
            // Clean up bitmaps
            if (resizedBitmap != originalBitmap) {
                originalBitmap.recycle()
            }
            resizedBitmap.recycle()
            
            return@withContext outputFile
        } catch (e: Exception) {
            android.util.Log.e("EditProfileActivity", "Error processing avatar image: ${e.message}", e)
            return@withContext null
        }
    }
}