const { Conversation, Message, User } = require('../models');
const { Op } = require('sequelize');

// Lấy danh sách cuộc trò chuyện
exports.getConversations = async (req, res) => {
  try {
    const userId = req.user.id;

    const conversations = await Conversation.findAll({
      where: {
        [Op.or]: [
          { user1_id: userId },
          { user2_id: userId }
        ]
      },
      include: [
        {
          model: User,
          as: 'user1',
          attributes: ['id', 'full_name', 'avatar_url']
        },
        {
          model: User,
          as: 'user2',
          attributes: ['id', 'full_name', 'avatar_url']
        }
      ],
      order: [['last_message_at', 'DESC']]
    });

    res.json({
      success: true,
      data: conversations
    });
  } catch (error) {
    res.status(500).json({
      success: false,
      message: 'Lỗi server',
      error: error.message
    });
  }
};

// Lấy tin nhắn của một cuộc trò chuyện
exports.getMessages = async (req, res) => {
  try {
    const { id } = req.params;
    const userId = req.user.id;
    const { page = 1, limit = 50 } = req.query;
    const offset = (page - 1) * limit;

    // Kiểm tra quyền truy cập cuộc trò chuyện
    const conversation = await Conversation.findOne({
      where: {
        id,
        [Op.or]: [
          { user1_id: userId },
          { user2_id: userId }
        ]
      }
    });

    if (!conversation) {
      return res.status(404).json({
        success: false,
        message: 'Cuộc trò chuyện không tồn tại hoặc bạn không có quyền truy cập'
      });
    }

    const { count, rows } = await Message.findAndCountAll({
      where: { conversation_id: id },
      include: [
        {
          model: User,
          as: 'sender',
          attributes: ['id', 'full_name', 'avatar_url']
        }
      ],
      limit: parseInt(limit),
      offset: parseInt(offset),
      order: [['created_at', 'DESC']]
    });

    res.json({
      success: true,
      data: {
        messages: rows.reverse(),
        pagination: {
          total: count,
          page: parseInt(page),
          limit: parseInt(limit),
          totalPages: Math.ceil(count / limit)
        }
      }
    });
  } catch (error) {
    res.status(500).json({
      success: false,
      message: 'Lỗi server',
      error: error.message
    });
  }
};

// Tạo hoặc lấy cuộc trò chuyện
exports.createOrGetConversation = async (req, res) => {
  try {
    const userId = req.user.id;
    const { other_user_id } = req.body;

    if (userId === other_user_id) {
      return res.status(400).json({
        success: false,
        message: 'Không thể tạo cuộc trò chuyện với chính mình'
      });
    }

    // Tìm cuộc trò chuyện đã tồn tại
    let conversation = await Conversation.findOne({
      where: {
        [Op.or]: [
          { user1_id: userId, user2_id: other_user_id },
          { user1_id: other_user_id, user2_id: userId }
        ]
      }
    });

    // Nếu chưa có, tạo mới
    if (!conversation) {
      conversation = await Conversation.create({
        user1_id: userId,
        user2_id: other_user_id
      });
    }

    const fullConversation = await Conversation.findByPk(conversation.id, {
      include: [
        {
          model: User,
          as: 'user1',
          attributes: ['id', 'full_name', 'avatar_url']
        },
        {
          model: User,
          as: 'user2',
          attributes: ['id', 'full_name', 'avatar_url']
        }
      ]
    });

    res.json({
      success: true,
      data: fullConversation
    });
  } catch (error) {
    res.status(500).json({
      success: false,
      message: 'Lỗi server',
      error: error.message
    });
  }
};

// Gửi tin nhắn (sẽ được xử lý qua Socket.io)
exports.sendMessage = async (req, res) => {
  try {
    const { id } = req.params;
    const { content } = req.body;
    const userId = req.user.id;

    // Kiểm tra quyền truy cập
    const conversation = await Conversation.findOne({
      where: {
        id,
        [Op.or]: [
          { user1_id: userId },
          { user2_id: userId }
        ]
      }
    });

    if (!conversation) {
      return res.status(404).json({
        success: false,
        message: 'Cuộc trò chuyện không tồn tại'
      });
    }

    const message = await Message.create({
      conversation_id: id,
      sender_id: userId,
      content
    });

    // Cập nhật last_message
    await conversation.update({
      last_message: content,
      last_message_at: new Date()
    });

    const fullMessage = await Message.findByPk(message.id, {
      include: [
        {
          model: User,
          as: 'sender',
          attributes: ['id', 'full_name', 'avatar_url']
        }
      ]
    });

    res.status(201).json({
      success: true,
      message: 'Gửi tin nhắn thành công',
      data: fullMessage
    });
  } catch (error) {
    res.status(500).json({
      success: false,
      message: 'Lỗi server',
      error: error.message
    });
  }
};


