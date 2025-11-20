package com.app.clothexchange.ui.auth

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.app.clothexchange.databinding.ActivityLoginBinding
import com.app.clothexchange.ui.main.MainActivity
import com.app.clothexchange.utils.Resource
import com.app.clothexchange.utils.showToast
import com.app.clothexchange.viewmodel.AuthViewModel

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private val viewModel: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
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
        viewModel.loginResult.observe(this) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.progressBar.visibility = View.VISIBLE
                    binding.btnLogin.isEnabled = false
                }
                is Resource.Success -> {
                    binding.progressBar.visibility = View.GONE
                    binding.btnLogin.isEnabled = true
                    showToast("Đăng nhập thành công!")
                    
                    val intent = Intent(this, MainActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                    finish()
                }
                is Resource.Error -> {
                    binding.progressBar.visibility = View.GONE
                    binding.btnLogin.isEnabled = true
                    showToast(resource.message ?: "Đăng nhập thất bại")
                }
            }
        }
    }

    private fun setupListeners() {
        binding.btnLogin.setOnClickListener {
            val emailOrPhone = binding.etEmailOrPhone.text.toString().trim()
            val password = binding.etPassword.text.toString()

            if (emailOrPhone.isEmpty()) {
                binding.etEmailOrPhone.error = "Vui lòng nhập email hoặc số điện thoại"
                return@setOnClickListener
            }

            if (password.isEmpty()) {
                binding.etPassword.error = "Vui lòng nhập mật khẩu"
                return@setOnClickListener
            }

            viewModel.login(emailOrPhone, password)
        }

        binding.tvRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }
}




