package com.app.clothexchange.ui.auth

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.app.clothexchange.databinding.ActivityRegisterBinding
import com.app.clothexchange.ui.main.MainActivity
import com.app.clothexchange.utils.Resource
import com.app.clothexchange.utils.showToast
import com.app.clothexchange.viewmodel.AuthViewModel

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding
    private val viewModel: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupAnimations()
        setupObservers()
        setupListeners()
    }

    private fun setupAnimations() {
        // Fade in logo
        binding.ivLogo.alpha = 0f
        binding.ivLogo.animate()
            .alpha(1f)
            .setDuration(600)
            .start()

        // Slide up form card
        binding.cardForm.alpha = 0f
        binding.cardForm.translationY = 100f
        binding.cardForm.animate()
            .alpha(1f)
            .translationY(0f)
            .setDuration(700)
            .setStartDelay(200)
            .start()
    }

    private fun setupObservers() {
        viewModel.registerResult.observe(this) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.progressBar.visibility = View.VISIBLE
                    binding.btnRegister.isEnabled = false
                }
                is Resource.Success -> {
                    binding.progressBar.visibility = View.GONE
                    binding.btnRegister.isEnabled = true
                    showToast("Đăng ký thành công! Vui lòng đăng nhập")
                    
                    // Chuyển về trang đăng nhập
                    val intent = Intent(this, LoginActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                    startActivity(intent)
                    finish()
                }
                is Resource.Error -> {
                    binding.progressBar.visibility = View.GONE
                    binding.btnRegister.isEnabled = true
                    showToast(resource.message ?: "Đăng ký thất bại")
                }
            }
        }
    }

    private fun setupListeners() {
        binding.btnRegister.setOnClickListener {
            val fullName = binding.etFullName.text.toString().trim()
            val email = binding.etEmail.text.toString().trim()
            val phone = binding.etPhone.text.toString().trim()
            val password = binding.etPassword.text.toString()
            val confirmPassword = binding.etConfirmPassword.text.toString()

            if (fullName.isEmpty()) {
                binding.etFullName.error = "Vui lòng nhập họ tên"
                return@setOnClickListener
            }

            if (email.isEmpty() && phone.isEmpty()) {
                showToast("Vui lòng nhập email hoặc số điện thoại")
                return@setOnClickListener
            }

            if (password.isEmpty()) {
                binding.etPassword.error = "Vui lòng nhập mật khẩu"
                return@setOnClickListener
            }

            if (password.length < 6) {
                binding.etPassword.error = "Mật khẩu phải có ít nhất 6 ký tự"
                return@setOnClickListener
            }

            if (password != confirmPassword) {
                binding.etConfirmPassword.error = "Mật khẩu không khớp"
                return@setOnClickListener
            }

            viewModel.register(
                fullName,
                email.ifEmpty { null },
                phone.ifEmpty { null },
                password
            )
        }

        binding.tvLogin.setOnClickListener {
            finish()
        }
    }
}




