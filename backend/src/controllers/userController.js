const { User, Product } = require('../models');

// Lấy thông tin user khác (public profile)
exports.getUserById = async (req, res) => {
  try {
    const { id } = req.params;

    const user = await User.findByPk(id, {
      attributes: ['id', 'full_name', 'avatar_url', 'bio', 'created_at'],
      include: [
        {
          model: Product,
          as: 'products',
          where: { status: 'available' },
          required: false,
          limit: 10,
          order: [['created_at', 'DESC']]
        }
      ]
    });

    if (!user) {
      return res.status(404).json({
        success: false,
        message: 'Người dùng không tồn tại'
      });
    }

    res.json({
      success: true,
      data: user
    });
  } catch (error) {
    res.status(500).json({
      success: false,
      message: 'Lỗi server',
      error: error.message
    });
  }
};

// Lấy sản phẩm của một user
exports.getUserProducts = async (req, res) => {
  try {
    const { id } = req.params;
    const { page = 1, limit = 20, status = 'available' } = req.query;
    const offset = (page - 1) * limit;

    const { count, rows } = await Product.findAndCountAll({
      where: {
        user_id: id,
        status
      },
      limit: parseInt(limit),
      offset: parseInt(offset),
      order: [['created_at', 'DESC']]
    });

    res.json({
      success: true,
      data: {
        products: rows,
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

// Thống kê user
exports.getUserStats = async (req, res) => {
  try {
    const userId = req.user.id;

    const totalProducts = await Product.count({
      where: { user_id: userId }
    });

    const activeProducts = await Product.count({
      where: { user_id: userId, status: 'available' }
    });

    const soldProducts = await Product.count({
      where: { user_id: userId, status: 'sold' }
    });

    res.json({
      success: true,
      data: {
        totalProducts,
        activeProducts,
        soldProducts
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












