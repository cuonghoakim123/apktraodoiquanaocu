const express = require('express');
const router = express.Router();
const commentController = require('../controllers/commentController');
const { authenticate } = require('../middleware/auth');

// Lấy danh sách bình luận của sản phẩm (public)
router.get('/products/:productId/comments', commentController.getComments);

// Thêm bình luận (yêu cầu authentication)
router.post('/products/:productId/comments', authenticate, commentController.createComment);

// Xóa bình luận (yêu cầu authentication)
router.delete('/comments/:id', authenticate, commentController.deleteComment);

module.exports = router;


