package com.app.clothexchange.ui.product

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.view.View
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.app.clothexchange.databinding.ActivityAddProductBinding
import com.app.clothexchange.utils.Resource
import com.app.clothexchange.utils.showToast
import com.app.clothexchange.viewmodel.ProductViewModel
import com.github.dhaval2404.imagepicker.ImagePicker
import java.io.File

class AddProductActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddProductBinding
    private val viewModel: ProductViewModel by viewModels()
    private val selectedImages = mutableListOf<Uri>()
    private val selectedImageFiles = mutableListOf<File>()

    // Launcher cho chọn nhiều ảnh từ thư viện
    private val multipleImagesLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            result.data?.let { intent ->
                // Xử lý nhiều ảnh
                intent.clipData?.let { clipData ->
                    for (i in 0 until clipData.itemCount) {
                        val uri = clipData.getItemAt(i).uri
                        selectedImages.add(uri)
                    }
                } ?: run {
                    // Xử lý 1 ảnh
                    intent.data?.let { uri ->
                        selectedImages.add(uri)
                    }
                }
                updateImageCount()
                convertUrisToFiles()
            }
        }
    }

    // Launcher cho chụp ảnh
    private val cameraLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val uri: Uri? = result.data?.data
            uri?.let {
                selectedImages.add(it)
                updateImageCount()
                convertUrisToFiles()
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddProductBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupObservers()
        setupListeners()
    }

    private fun setupObservers() {
        viewModel.createProductResult.observe(this) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.progressBar.visibility = View.VISIBLE
                    binding.btnCreate.isEnabled = false
                }
                is Resource.Success -> {
                    binding.progressBar.visibility = View.GONE
                    binding.btnCreate.isEnabled = true
                    showToast("Tạo sản phẩm thành công!")
                    finish()
                }
                is Resource.Error -> {
                    binding.progressBar.visibility = View.GONE
                    binding.btnCreate.isEnabled = true
                    showToast(resource.message ?: "Tạo sản phẩm thất bại")
                }
            }
        }

    }

    private fun setupListeners() {
        // Nút chọn ảnh từ thư viện
        binding.btnSelectImages.setOnClickListener {
            openGallery()
        }

        binding.btnCreate.setOnClickListener {
            createProduct()
        }

        binding.btnBack.setOnClickListener {
            finish()
        }
    }
    
    private fun openGallery() {
        val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI).apply {
            type = "image/*"
            putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true)
        }
        multipleImagesLauncher.launch(intent)
    }
    
    private fun openCamera() {
        ImagePicker.with(this)
            .cameraOnly()
            .compress(1024)
            .maxResultSize(1080, 1080)
            .createIntent { intent ->
                cameraLauncher.launch(intent)
            }
    }
    
    private fun updateImageCount() {
        binding.tvImageCount.text = "${selectedImages.size} ảnh đã chọn"
        binding.tvImageCount.visibility = if (selectedImages.isEmpty()) View.GONE else View.VISIBLE
    }
    
    private fun convertUrisToFiles() {
        selectedImageFiles.clear()
        selectedImages.forEach { uri ->
            try {
                // Lấy thông tin file gốc
                val cursor = contentResolver.query(uri, null, null, null, null)
                var fileName = "image_${System.currentTimeMillis()}.jpg"
                
                cursor?.use { 
                    if (it.moveToFirst()) {
                        val nameIndex = it.getColumnIndex("_display_name")
                        if (nameIndex != -1) {
                            val originalName = it.getString(nameIndex)
                            if (originalName != null) {
                                fileName = originalName
                            }
                        }
                    }
                }

                // Đảm bảo extension hợp lệ
                if (!fileName.matches(".*\\.(jpg|jpeg|png|gif|webp)$".toRegex(RegexOption.IGNORE_CASE))) {
                    fileName = "image_${System.currentTimeMillis()}.jpg"
                }

                val inputStream = contentResolver.openInputStream(uri)
                val file = File(cacheDir, fileName)
                
                inputStream?.use { input ->
                    file.outputStream().use { output ->
                        input.copyTo(output)
                    }
                }
                
                // Kiểm tra file size (max 5MB như backend)
                val maxSize = 5 * 1024 * 1024 // 5MB
                if (file.length() > maxSize) {
                    showToast("File ${file.name} quá lớn (tối đa 5MB)")
                    file.delete()
                    return@forEach
                }
                
                selectedImageFiles.add(file)
                android.util.Log.d("AddProductActivity", "Converted URI to file: ${file.absolutePath}, size: ${file.length()}, name: ${file.name}")
            } catch (e: Exception) {
                android.util.Log.e("AddProductActivity", "Error converting URI to file", e)
                showToast("Lỗi xử lý ảnh: ${e.message}")
                e.printStackTrace()
            }
        }
        android.util.Log.d("AddProductActivity", "Total files converted: ${selectedImageFiles.size}")
    }

    private fun createProduct() {
        val title = binding.etTitle.text.toString().trim()
        val description = binding.etDescription.text.toString().trim()
        val priceStr = binding.etPrice.text.toString().trim()
        val isExchange = binding.switchExchange.isChecked
        val size = binding.etSize.text.toString().trim()
        val brand = binding.etBrand.text.toString().trim()
        val color = binding.etColor.text.toString().trim()

        if (title.isEmpty()) {
            binding.etTitle.error = "Vui lòng nhập tiêu đề"
            return
        }

        if (selectedImages.isEmpty()) {
            showToast("Vui lòng chọn ít nhất 1 ảnh")
            return
        }

        val price = if (!isExchange && priceStr.isNotEmpty()) {
            priceStr.toDoubleOrNull()
        } else null

        android.util.Log.d("AddProductActivity", "Creating product with ${selectedImageFiles.size} files")
        selectedImageFiles.forEachIndexed { index, file ->
            android.util.Log.d("AddProductActivity", "File $index: ${file.name}, size: ${file.length()}, exists: ${file.exists()}")
        }

        viewModel.createProduct(
            title = title,
            description = description.ifEmpty { null },
            price = price,
            isExchange = isExchange,
            conditionStatus = "like_new", // Default or from spinner
            size = size.ifEmpty { null },
            brand = brand.ifEmpty { null },
            color = color.ifEmpty { null },
            categoryId = null,
            imageFiles = selectedImageFiles
        )
    }
}


