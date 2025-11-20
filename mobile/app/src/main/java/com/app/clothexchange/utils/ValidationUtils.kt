package com.app.clothexchange.utils

import android.util.Patterns

object ValidationUtils {

    fun isValidEmail(email: String): Boolean {
        return email.isNotEmpty() && Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    fun isValidPhone(phone: String): Boolean {
        val phoneRegex = "^[0-9]{10,11}$".toRegex()
        return phone.matches(phoneRegex)
    }

    fun isValidPassword(password: String): Boolean {
        return password.length >= 6
    }

    fun isValidName(name: String): Boolean {
        return name.isNotEmpty() && name.length >= 2
    }

    fun isValidPrice(price: String): Boolean {
        return try {
            val priceValue = price.toDouble()
            priceValue >= 0
        } catch (e: NumberFormatException) {
            false
        }
    }

    fun passwordsMatch(password: String, confirmPassword: String): Boolean {
        return password == confirmPassword
    }

    fun isEmailOrPhone(input: String): Boolean {
        return isValidEmail(input) || isValidPhone(input)
    }

    data class ValidationResult(
        val isValid: Boolean,
        val errorMessage: String? = null
    )

    fun validateRegistration(
        fullName: String,
        email: String?,
        phone: String?,
        password: String,
        confirmPassword: String
    ): ValidationResult {
        return when {
            !isValidName(fullName) -> {
                ValidationResult(false, "Họ tên phải có ít nhất 2 ký tự")
            }
            email.isNullOrEmpty() && phone.isNullOrEmpty() -> {
                ValidationResult(false, "Vui lòng nhập email hoặc số điện thoại")
            }
            !email.isNullOrEmpty() && !isValidEmail(email) -> {
                ValidationResult(false, "Email không hợp lệ")
            }
            !phone.isNullOrEmpty() && !isValidPhone(phone) -> {
                ValidationResult(false, "Số điện thoại không hợp lệ")
            }
            !isValidPassword(password) -> {
                ValidationResult(false, "Mật khẩu phải có ít nhất 6 ký tự")
            }
            !passwordsMatch(password, confirmPassword) -> {
                ValidationResult(false, "Mật khẩu xác nhận không khớp")
            }
            else -> ValidationResult(true)
        }
    }

    fun validateLogin(emailOrPhone: String, password: String): ValidationResult {
        return when {
            emailOrPhone.isEmpty() -> {
                ValidationResult(false, "Vui lòng nhập email hoặc số điện thoại")
            }
            password.isEmpty() -> {
                ValidationResult(false, "Vui lòng nhập mật khẩu")
            }
            else -> ValidationResult(true)
        }
    }

    fun validateProduct(
        title: String,
        price: String?,
        isExchange: Boolean
    ): ValidationResult {
        return when {
            title.isEmpty() || title.length < 5 -> {
                ValidationResult(false, "Tiêu đề phải có ít nhất 5 ký tự")
            }
            !isExchange && (price.isNullOrEmpty() || !isValidPrice(price)) -> {
                ValidationResult(false, "Giá không hợp lệ")
            }
            else -> ValidationResult(true)
        }
    }
}












