const { sequelize } = require('../config/database');

// Tạo thông báo
exports.createNotification = async (userId, type, title, content, referenceId = null) => {
  try {
    await sequelize.query(
      `INSERT INTO notifications (user_id, type, title, content, reference_id) 
       VALUES (?, ?, ?, ?, ?)`,
      {
        replacements: [userId, type, title, content, referenceId]
      }
    );
  } catch (error) {
    console.error('Error creating notification:', error);
  }
};

// Lấy danh sách thông báo
exports.getNotifications = async (req, res) => {
  try {
    const userId = req.user.id;
    const { page = 1, limit = 20 } = req.query;
    const offset = (page - 1) * limit;

    const [notifications] = await sequelize.query(
      `SELECT * FROM notifications 
       WHERE user_id = ? 
       ORDER BY created_at DESC 
       LIMIT ? OFFSET ?`,
      {
        replacements: [userId, parseInt(limit), parseInt(offset)]
      }
    );

    const [countResult] = await sequelize.query(
      'SELECT COUNT(*) as total FROM notifications WHERE user_id = ?',
      { replacements: [userId] }
    );

    const total = countResult[0].total;

    res.json({
      success: true,
      data: {
        notifications,
        pagination: {
          total,
          page: parseInt(page),
          limit: parseInt(limit),
          totalPages: Math.ceil(total / limit)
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

// Đánh dấu đã đọc
exports.markAsRead = async (req, res) => {
  try {
    const { id } = req.params;
    const userId = req.user.id;

    await sequelize.query(
      'UPDATE notifications SET is_read = TRUE WHERE id = ? AND user_id = ?',
      { replacements: [id, userId] }
    );

    res.json({
      success: true,
      message: 'Đã đánh dấu đã đọc'
    });
  } catch (error) {
    res.status(500).json({
      success: false,
      message: 'Lỗi server',
      error: error.message
    });
  }
};

// Đánh dấu tất cả đã đọc
exports.markAllAsRead = async (req, res) => {
  try {
    const userId = req.user.id;

    await sequelize.query(
      'UPDATE notifications SET is_read = TRUE WHERE user_id = ? AND is_read = FALSE',
      { replacements: [userId] }
    );

    res.json({
      success: true,
      message: 'Đã đánh dấu tất cả đã đọc'
    });
  } catch (error) {
    res.status(500).json({
      success: false,
      message: 'Lỗi server',
      error: error.message
    });
  }
};

// Đếm số thông báo chưa đọc
exports.getUnreadCount = async (req, res) => {
  try {
    const userId = req.user.id;

    const [result] = await sequelize.query(
      'SELECT COUNT(*) as count FROM notifications WHERE user_id = ? AND is_read = FALSE',
      { replacements: [userId] }
    );

    res.json({
      success: true,
      data: {
        unreadCount: result[0].count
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












