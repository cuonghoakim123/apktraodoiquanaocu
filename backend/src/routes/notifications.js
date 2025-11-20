const express = require('express');
const router = express.Router();
const notificationController = require('../controllers/notificationController');
const { authenticate } = require('../middleware/auth');

// Tất cả routes đều yêu cầu authentication
router.use(authenticate);

// Lấy danh sách thông báo
router.get('/', notificationController.getNotifications);

// Đếm số thông báo chưa đọc
router.get('/unread-count', notificationController.getUnreadCount);

// Đánh dấu một thông báo đã đọc
router.put('/:id/read', notificationController.markAsRead);

// Đánh dấu tất cả đã đọc
router.put('/read-all', notificationController.markAllAsRead);

module.exports = router;












