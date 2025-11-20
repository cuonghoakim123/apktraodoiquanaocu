const express = require('express');
const router = express.Router();
const chatController = require('../controllers/chatController');
const { authenticate } = require('../middleware/auth');

// Tất cả routes đều yêu cầu authentication
router.use(authenticate);

// Lấy danh sách cuộc trò chuyện
router.get('/', chatController.getConversations);

// Tạo hoặc lấy cuộc trò chuyện
router.post('/', chatController.createOrGetConversation);

// Lấy tin nhắn của một cuộc trò chuyện
router.get('/:id/messages', chatController.getMessages);

// Gửi tin nhắn
router.post('/:id/messages', chatController.sendMessage);

module.exports = router;


