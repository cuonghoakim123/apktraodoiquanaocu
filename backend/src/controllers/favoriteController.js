const { Favorite, Product, ProductImage, User, Category } = require('../models');

// Lấy danh sách sản phẩm yêu thích
exports.getFavorites = async (req, res) => {
  try {
    const userId = req.user.id;
    const { page = 1, limit = 20 } = req.query;
    const offset = (page - 1) * limit;

    const { count, rows } = await Favorite.findAndCountAll({
      where: { user_id: userId },
      include: [
        {
          model: Product,
          as: 'product',
          include: [
            {
              model: User,
              as: 'user',
              attributes: ['id', 'full_name', 'avatar_url']
            },
            {
              model: Category,
              as: 'category',
              attributes: ['id', 'name']
            },
            {
              model: ProductImage,
              as: 'images',
              limit: 1,
              where: { is_primary: true },
              required: false
            }
          ]
        }
      ],
      limit: parseInt(limit),
      offset: parseInt(offset),
      order: [['created_at', 'DESC']]
    });

    res.json({
      success: true,
      data: {
        favorites: rows,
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

// Thêm vào yêu thích
exports.addFavorite = async (req, res) => {
  try {
    const { productId } = req.params;
    const userId = req.user.id;

    // Kiểm tra sản phẩm tồn tại
    const product = await Product.findByPk(productId);
    if (!product) {
      return res.status(404).json({
        success: false,
        message: 'Sản phẩm không tồn tại'
      });
    }

    // Kiểm tra đã yêu thích chưa
    const existing = await Favorite.findOne({
      where: {
        user_id: userId,
        product_id: productId
      }
    });

    if (existing) {
      return res.status(400).json({
        success: false,
        message: 'Sản phẩm đã có trong danh sách yêu thích'
      });
    }

    await Favorite.create({
      user_id: userId,
      product_id: productId
    });

    res.status(201).json({
      success: true,
      message: 'Thêm vào yêu thích thành công'
    });
  } catch (error) {
    res.status(500).json({
      success: false,
      message: 'Lỗi server',
      error: error.message
    });
  }
};

// Xóa khỏi yêu thích
exports.removeFavorite = async (req, res) => {
  try {
    const { productId } = req.params;
    const userId = req.user.id;

    const favorite = await Favorite.findOne({
      where: {
        user_id: userId,
        product_id: productId
      }
    });

    if (!favorite) {
      return res.status(404).json({
        success: false,
        message: 'Sản phẩm không có trong danh sách yêu thích'
      });
    }

    await favorite.destroy();

    res.json({
      success: true,
      message: 'Xóa khỏi yêu thích thành công'
    });
  } catch (error) {
    res.status(500).json({
      success: false,
      message: 'Lỗi server',
      error: error.message
    });
  }
};


