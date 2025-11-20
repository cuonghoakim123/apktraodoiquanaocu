const express = require('express');
const router = express.Router();
const favoriteController = require('../controllers/favoriteController');
const { authenticate } = require('../middleware/auth');

// Tất cả routes đều yêu cầu authentication
router.use(authenticate);

// Lấy danh sách yêu thích
router.get('/', favoriteController.getFavorites);

// Thêm vào yêu thích
router.post('/:productId', favoriteController.addFavorite);

// Xóa khỏi yêu thích
router.delete('/:productId', favoriteController.removeFavorite);

module.exports = router;


