package com.app.clothexchange.ui.product

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.view.View
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.app.clothexchange.data.model.Product
import com.app.clothexchange.databinding.ActivityAddProductBinding
import com.app.clothexchange.utils.Resource
import com.app.clothexchange.utils.showToast
import com.app.clothexchange.viewmodel.ProductViewModel
import com.github.dhaval2404.imagepicker.ImagePicker
import java.io.File

class EditProductActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddProductBinding
    private val viewModel: ProductViewModel by viewModels()
    private val selectedImages = mutableListOf<Uri>()
    private val selectedImageFiles = mutableListOf<File>()
    private var productId: Int = 0
    private var currentProduct: Product? = null

    private val multipleImagesLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            result.data?.let { intent ->
                intent.clipData?.let { clipData ->
                    for (i in 0 until clipData.itemCount) {
                        val uri = clipData.getItemAt(i).uri
                        selectedImages.add(uri)
                    }
                } ?: run {
                    intent.data?.let { uri ->
                        selectedImages.add(uri)
                    }
                }
                updateImageCount()
                convertUrisToFiles()
            }
        }
    }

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

        productId = intent.getIntExtra("PRODUCT_ID", 0)
        if (productId == 0) {
            showToast("Lỗi: Không tìm thấy sản phẩm")
            finish()
            return
        }

        setupObservers()
        setupListeners()
        loadProductData()
    }

    private fun loadProductData() {
        viewModel.getProductById(productId)
    }

    private fun setupObservers() {
        viewModel.productDetailResult.observe(this) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.progressBar.visibility = View.VISIBLE
                }
                is Resource.Success -> {
                    binding.progressBar.visibility = View.GONE
                    currentProduct = resource.data
                    resource.data?.let { fillFormWithProductData(it) }
                }
                is Resource.Error -> {
                    binding.progressBar.visibility = View.GONE
                    showToast(resource.message ?: "Không thể tải sản phẩm")
                    finish()
                }
            }
        }

        viewModel.updateProductResult.observe(this) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.progressBar.visibility = View.VISIBLE
                    binding.btnCreate.isEnabled = false
                }
                is Resource.Success -> {
                    binding.progressBar.visibility = View.GONE
                    binding.btnCreate.isEnabled = true
                    showToast("Cập nhật sản phẩm thành công!")
                    setResult(RESULT_OK)
                    finish()
                }
                is Resource.Error -> {
                    binding.progressBar.visibility = View.GONE
                    binding.btnCreate.isEnabled = true
                    showToast(resource.message ?: "Cập nhật sản phẩm thất bại")
                }
            }
        }
    }

    private fun fillFormWithProductData(product: Product) {
        binding.etTitle.setText(product.title)
        binding.etDescription.setText(product.description ?: "")
        binding.etPrice.setText(product.price?.toString() ?: "")
        binding.switchExchange.isChecked = product.is_exchange
        binding.etSize.setText(product.size ?: "")
        binding.etBrand.setText(product.brand ?: "")
        binding.etColor.setText(product.color ?: "")
        
        // Update button text
        binding.btnCreate.text = "Cập Nhật"
    }

    private fun setupListeners() {
        binding.btnSelectImages.setOnClickListener {
            openGallery()
        }

        binding.btnCreate.setOnClickListener {
            updateProduct()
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

    private fun updateImageCount() {
        val totalImages = (currentProduct?.images?.size ?: 0) + selectedImages.size
        binding.tvImageCount.text = "$totalImages ảnh"
        binding.tvImageCount.visibility = View.VISIBLE
    }

    private fun convertUrisToFiles() {
        selectedImageFiles.clear()
        selectedImages.forEach { uri ->
            try {
                val inputStream = contentResolver.openInputStream(uri)
                val file = File(cacheDir, "image_${System.currentTimeMillis()}.jpg")
                inputStream?.use { input ->
                    file.outputStream().use { output ->
                        input.copyTo(output)
                    }
                }
                selectedImageFiles.add(file)
                android.util.Log.d("EditProductActivity", "Converted URI to file: ${file.absolutePath}")
            } catch (e: Exception) {
                android.util.Log.e("EditProductActivity", "Error converting URI to file", e)
            }
        }
    }

    private fun updateProduct() {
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

        val price = if (!isExchange && priceStr.isNotEmpty()) {
            priceStr.toDoubleOrNull()
        } else null

        viewModel.updateProduct(
            id = productId,
            title = title,
            description = description.ifEmpty { null },
            price = price,
            isExchange = isExchange,
            conditionStatus = currentProduct?.condition_status ?: "like_new",
            size = size.ifEmpty { null },
            brand = brand.ifEmpty { null },
            color = color.ifEmpty { null },
            categoryId = currentProduct?.category_id,
            imageFiles = if (selectedImageFiles.isNotEmpty()) selectedImageFiles else null
        )
    }
}
