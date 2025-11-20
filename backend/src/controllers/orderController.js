const { Order, Product, User } = require('../models');
const { Op } = require('sequelize');

// Get all orders for current user (as buyer or seller)
exports.getOrders = async (req, res) => {
  try {
    const userId = req.user.id;
    const { page = 1, limit = 20, status } = req.query;

    const offset = (page - 1) * limit;
    const where = {
      [Op.or]: [
        { buyer_id: userId },
        { seller_id: userId }
      ]
    };

    if (status) {
      where.status = status;
    }

    const { count, rows } = await Order.findAndCountAll({
      where,
      include: [
        {
          model: Product,
          as: 'product',
          include: [
            {
              model: User,
              as: 'user',
              attributes: ['id', 'full_name', 'avatar_url']
            }
          ]
        },
        {
          model: User,
          as: 'buyer',
          attributes: ['id', 'full_name', 'avatar_url']
        },
        {
          model: User,
          as: 'seller',
          attributes: ['id', 'full_name', 'avatar_url']
        }
      ],
      order: [['created_at', 'DESC']],
      limit: parseInt(limit),
      offset: parseInt(offset)
    });

    res.json({
      success: true,
      data: rows,
      pagination: {
        total: count,
        page: parseInt(page),
        limit: parseInt(limit),
        totalPages: Math.ceil(count / limit)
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

// Create new order
exports.createOrder = async (req, res) => {
  try {
    const userId = req.user.id;
    const { product_id, buyer_address, buyer_phone, notes } = req.body;

    // Validate input
    if (!product_id) {
      return res.status(400).json({
        success: false,
        message: 'Vui lòng chọn sản phẩm'
      });
    }

    // Get product
    const product = await Product.findByPk(product_id);
    if (!product) {
      return res.status(404).json({
        success: false,
        message: 'Không tìm thấy sản phẩm'
      });
    }

    // Check if product is available
    if (product.status !== 'available') {
      return res.status(400).json({
        success: false,
        message: 'Sản phẩm không khả dụng'
      });
    }

    // Check if user is trying to order their own product
    if (product.user_id === userId) {
      return res.status(400).json({
        success: false,
        message: 'Bạn không thể đặt hàng sản phẩm của chính mình'
      });
    }

    // Create order
    const order = await Order.create({
      buyer_id: userId,
      seller_id: product.user_id,
      product_id: product_id,
      buyer_address: buyer_address || null,
      buyer_phone: buyer_phone || null,
      notes: notes || null,
      status: 'pending'
    });

    // Update product status to reserved
    await product.update({ status: 'reserved' });

    const orderWithRelations = await Order.findByPk(order.id, {
      include: [
        {
          model: Product,
          as: 'product',
          include: [
            {
              model: User,
              as: 'user',
              attributes: ['id', 'full_name', 'avatar_url']
            }
          ]
        },
        {
          model: User,
          as: 'buyer',
          attributes: ['id', 'full_name', 'avatar_url']
        },
        {
          model: User,
          as: 'seller',
          attributes: ['id', 'full_name', 'avatar_url']
        }
      ]
    });

    res.status(201).json({
      success: true,
      message: 'Tạo đơn hàng thành công',
      data: orderWithRelations
    });
  } catch (error) {
    res.status(500).json({
      success: false,
      message: 'Lỗi server',
      error: error.message
    });
  }
};

// Update order status (accept/reject/complete/cancel)
exports.updateOrderStatus = async (req, res) => {
  try {
    const userId = req.user.id;
    const { id } = req.params;
    const { status } = req.body;

    const validStatuses = ['pending', 'accepted', 'rejected', 'completed', 'cancelled'];
    if (!validStatuses.includes(status)) {
      return res.status(400).json({
        success: false,
        message: 'Trạng thái không hợp lệ'
      });
    }

    const order = await Order.findByPk(id);
    if (!order) {
      return res.status(404).json({
        success: false,
        message: 'Không tìm thấy đơn hàng'
      });
    }

    // Check permissions
    if (order.buyer_id !== userId && order.seller_id !== userId) {
      return res.status(403).json({
        success: false,
        message: 'Bạn không có quyền thực hiện thao tác này'
      });
    }

    // Update order
    await order.update({ status });

    // Update product status if order is completed or cancelled
    if (status === 'completed') {
      await Product.update(
        { status: 'sold' },
        { where: { id: order.product_id } }
      );
    } else if (status === 'cancelled' || status === 'rejected') {
      await Product.update(
        { status: 'available' },
        { where: { id: order.product_id } }
      );
    }

    const updatedOrder = await Order.findByPk(id, {
      include: [
        {
          model: Product,
          as: 'product',
          include: [
            {
              model: User,
              as: 'user',
              attributes: ['id', 'full_name', 'avatar_url']
            }
          ]
        },
        {
          model: User,
          as: 'buyer',
          attributes: ['id', 'full_name', 'avatar_url']
        },
        {
          model: User,
          as: 'seller',
          attributes: ['id', 'full_name', 'avatar_url']
        }
      ]
    });

    res.json({
      success: true,
      message: 'Cập nhật trạng thái đơn hàng thành công',
      data: updatedOrder
    });
  } catch (error) {
    res.status(500).json({
      success: false,
      message: 'Lỗi server',
      error: error.message
    });
  }
};

// Get order by ID
exports.getOrderById = async (req, res) => {
  try {
    const userId = req.user.id;
    const { id } = req.params;

    const order = await Order.findByPk(id, {
      include: [
        {
          model: Product,
          as: 'product',
          include: [
            {
              model: User,
              as: 'user',
              attributes: ['id', 'full_name', 'avatar_url']
            }
          ]
        },
        {
          model: User,
          as: 'buyer',
          attributes: ['id', 'full_name', 'avatar_url']
        },
        {
          model: User,
          as: 'seller',
          attributes: ['id', 'full_name', 'avatar_url']
        }
      ]
    });

    if (!order) {
      return res.status(404).json({
        success: false,
        message: 'Không tìm thấy đơn hàng'
      });
    }

    // Check permissions
    if (order.buyer_id !== userId && order.seller_id !== userId) {
      return res.status(403).json({
        success: false,
        message: 'Bạn không có quyền xem đơn hàng này'
      });
    }

    res.json({
      success: true,
      data: order
    });
  } catch (error) {
    res.status(500).json({
      success: false,
      message: 'Lỗi server',
      error: error.message
    });
  }
};

