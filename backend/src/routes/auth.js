const express = require('express');
const router = express.Router();
const authController = require('../controllers/authController');
const { authenticate } = require('../middleware/auth');
const { registerValidation, loginValidation, validate } = require('../middleware/validator');
const upload = require('../middleware/upload');

// Đăng ký
router.post('/register', registerValidation, validate, authController.register);

// Đăng nhập
router.post('/login', loginValidation, validate, authController.login);

// Lấy thông tin profile (yêu cầu authentication)
router.get('/profile', authenticate, authController.getProfile);

// Cập nhật profile (yêu cầu authentication)
router.put('/profile', authenticate, upload.single('avatar'), authController.updateProfile);

module.exports = router;


