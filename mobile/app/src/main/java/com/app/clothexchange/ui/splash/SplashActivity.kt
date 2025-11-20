package com.app.clothexchange.ui.splash

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.app.clothexchange.ClothExchangeApp
import com.app.clothexchange.databinding.ActivitySplashBinding
import com.app.clothexchange.ui.auth.LoginActivity
import com.app.clothexchange.ui.main.MainActivity
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

@SuppressLint("CustomSplashScreen")
class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        checkAuthStatus()
    }

    private fun checkAuthStatus() {
        lifecycleScope.launch {
            delay(2000) // Delay 2 giây để hiển thị splash
            
            val token = ClothExchangeApp.instance.preferencesManager.authToken.first()
            
            val intent = if (token.isNullOrEmpty()) {
                Intent(this@SplashActivity, LoginActivity::class.java)
            } else {
                Intent(this@SplashActivity, MainActivity::class.java)
            }
            
            startActivity(intent)
            finish()
        }
    }
}












