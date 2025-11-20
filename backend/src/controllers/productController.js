const { Product, ProductImage, User, Category, Favorite, Comment } = require('../models');
const { Op } = require('sequelize');

// Lấy danh sách sản phẩm
exports.getProducts = async (req, res) => {
  try {
    const {
      page = 1,
      limit = 20,
      category_id,
      min_price,
      max_price,
      condition_status,
      size,
      brand,
      search,
      user_id,
      status
    } = req.query;

    const offset = (page - 1) * limit;
    const where = {};
    
    // Only filter by status if provided and not empty
    if (status && status.trim() !== '') {
      where.status = status;
    } else if (!user_id) {
      // Default to available only if not filtering by user_id
      where.status = 'available';
    }

    // Filters
    if (category_id) where.category_id = category_id;
    if (condition_status) where.condition_status = condition_status;
    if (size) where.size = size;
    if (brand) where.brand = { [Op.like]: `%${brand}%` };
    if (user_id) where.user_id = user_id;
    
    if (min_price || max_price) {
      where.price = {};
      if (min_price) where.price[Op.gte] = min_price;
      if (max_price) where.price[Op.lte] = max_price;
    }

    if (search) {
      where[Op.or] = [
        { title: { [Op.like]: `%${search}%` } },
        { description: { [Op.like]: `%${search}%` } }
      ];
    }

    const { count, rows } = await Product.findAndCountAll({
      where,
      limit: parseInt(limit),
      offset: parseInt(offset),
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
      ],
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
    console.error('Get products error:', error);
    res.status(500).json({
      success: false,
      message: 'Lỗi server',
      error: error.message
    });
  }
};

// Lấy chi tiết sản phẩm
exports.getProductById = async (req, res) => {
  try {
    const { id } = req.params;

    const product = await Product.findByPk(id, {
      include: [
        {
          model: User,
          as: 'user',
          attributes: ['id', 'full_name', 'avatar_url', 'phone']
        },
        {
          model: Category,
          as: 'category',
          attributes: ['id', 'name']
        },
        {
          model: ProductImage,
          as: 'images'
        }
      ]
    });

    if (!product) {
      return res.status(404).json({
        success: false,
        message: 'Sản phẩm không tồn tại'
      });
    }

    // Tăng view count
    await product.increment('view_count');

    res.json({
      success: true,
      data: product
    });
  } catch (error) {
    res.status(500).json({
      success: false,
      message: 'Lỗi server',
      error: error.message
    });
  }
};

// Tạo sản phẩm mới
exports.createProduct = async (req, res) => {
  try {
    const {
      title,
      description,
      price,
      is_exchange,
      condition_status,
      size,
      brand,
      color,
      category_id
    } = req.body;

    const userId = req.user.id;

    // Tạo sản phẩm
    const product = await Product.create({
      user_id: userId,
      category_id,
      title,
      description,
      price: is_exchange ? null : price,
      is_exchange: is_exchange || false,
      condition_status,
      size,
      brand,
      color
    });

    // Upload hình ảnh nếu có
    if (req.files && req.files.length > 0) {
      const images = req.files.map((file, index) => ({
        product_id: product.id,
        image_url: `/uploads/${file.filename}`,
        is_primary: index === 0
      }));
      await ProductImage.bulkCreate(images);
    }

    // Lấy sản phẩm với đầy đủ thông tin
    const fullProduct = await Product.findByPk(product.id, {
      include: [
        { model: User, as: 'user', attributes: ['id', 'full_name', 'avatar_url'] },
        { model: Category, as: 'category' },
        { model: ProductImage, as: 'images' }
      ]
    });

    res.status(201).json({
      success: true,
      message: 'Tạo sản phẩm thành công',
      data: fullProduct
    });
  } catch (error) {
    console.error('Create product error:', error);
    res.status(500).json({
      success: false,
      message: 'Lỗi server',
      error: error.message
    });
  }
};

// Cập nhật sản phẩm
exports.updateProduct = async (req, res) => {
  try {
    const { id } = req.params;
    const userId = req.user.id;

    const product = await Product.findByPk(id);

    if (!product) {
      return res.status(404).json({
        success: false,
        message: 'Sản phẩm không tồn tại'
      });
    }

    // Kiểm tra quyền sở hữu
    if (product.user_id !== userId) {
      return res.status(403).json({
        success: false,
        message: 'Bạn không có quyền cập nhật sản phẩm này'
      });
    }

    // Cập nhật thông tin
    const {
      title,
      description,
      price,
      is_exchange,
      condition_status,
      size,
      brand,
      color,
      category_id
    } = req.body;

    await product.update({
      title: title || product.title,
      description: description !== undefined ? description : product.description,
      price: is_exchange ? null : (price !== undefined ? price : product.price),
      is_exchange: is_exchange !== undefined ? is_exchange : product.is_exchange,
      condition_status: condition_status || product.condition_status,
      size: size !== undefined ? size : product.size,
      brand: brand !== undefined ? brand : product.brand,
      color: color !== undefined ? color : product.color,
      category_id: category_id !== undefined ? category_id : product.category_id
    });

    // Upload hình ảnh mới nếu có
    if (req.files && req.files.length > 0) {
      const existingImagesCount = await ProductImage.count({ where: { product_id: product.id } });
      const images = req.files.map((file, index) => ({
        product_id: product.id,
        image_url: `/uploads/${file.filename}`,
        is_primary: index === 0 && existingImagesCount === 0
      }));
      await ProductImage.bulkCreate(images);
    }

    const updatedProduct = await Product.findByPk(id, {
      include: [
        { model: User, as: 'user', attributes: ['id', 'full_name', 'avatar_url'] },
        { model: Category, as: 'category' },
        { model: ProductImage, as: 'images' }
      ]
    });

    res.json({
      success: true,
      message: 'Cập nhật sản phẩm thành công',
      data: updatedProduct
    });
  } catch (error) {
    console.error('Update product error:', error);
    res.status(500).json({
      success: false,
      message: 'Lỗi server',
      error: error.message
    });
  }
};

// Xóa sản phẩm
exports.deleteProduct = async (req, res) => {
  try {
    const { id } = req.params;
    const userId = req.user.id;

    const product = await Product.findByPk(id);

    if (!product) {
      return res.status(404).json({
        success: false,
        message: 'Sản phẩm không tồn tại'
      });
    }

    // Kiểm tra quyền sở hữu
    if (product.user_id !== userId) {
      return res.status(403).json({
        success: false,
        message: 'Bạn không có quyền xóa sản phẩm này'
      });
    }

    await product.destroy();

    res.json({
      success: true,
      message: 'Xóa sản phẩm thành công'
    });
  } catch (error) {
    res.status(500).json({
      success: false,
      message: 'Lỗi server',
      error: error.message
    });
  }
};


