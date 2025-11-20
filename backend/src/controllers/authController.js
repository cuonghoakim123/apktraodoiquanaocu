const jwt = require('jsonwebtoken');
const jwtConfig = require('../config/jwt');
const { User } = require('../models');
const { Op } = require('sequelize');

// Tạo JWT token
const generateToken = (userId) => {
  return jwt.sign({ id: userId }, jwtConfig.secret, {
    expiresIn: jwtConfig.expiresIn
  });
};

// Đăng ký tài khoản
exports.register = async (req, res) => {
  try {
    const { full_name, email, phone, password } = req.body;

    // Kiểm tra email hoặc phone đã tồn tại
    const existingUser = await User.findOne({
      where: {
        [Op.or]: [
          email ? { email } : {},
          phone ? { phone } : {}
        ]
      }
    });

    if (existingUser) {
      return res.status(400).json({
        success: false,
        message: 'Email hoặc số điện thoại đã được sử dụng'
      });
    }

    // Tạo user mới
    const user = await User.create({
      full_name,
      email,
      phone,
      password_hash: password
    });

    // Tạo token
    const token = generateToken(user.id);

    res.status(201).json({
      success: true,
      message: 'Đăng ký thành công',
      data: {
        user: user.toJSON(),
        token
      }
    });
  } catch (error) {
    console.error('Register error:', error);
    res.status(500).json({
      success: false,
      message: 'Lỗi server',
      error: error.message
    });
  }
};

// Đăng nhập
exports.login = async (req, res) => {
  try {
    const { email_or_phone, password } = req.body;

    // Tìm user theo email hoặc phone
    const user = await User.findOne({
      where: {
        [Op.or]: [
          { email: email_or_phone },
          { phone: email_or_phone }
        ]
      }
    });

    if (!user) {
      return res.status(401).json({
        success: false,
        message: 'Email/Số điện thoại hoặc mật khẩu không đúng'
      });
    }

    // Kiểm tra password
    const isPasswordValid = await user.comparePassword(password);
    if (!isPasswordValid) {
      return res.status(401).json({
        success: false,
        message: 'Email/Số điện thoại hoặc mật khẩu không đúng'
      });
    }

    // Tạo token
    const token = generateToken(user.id);

    res.json({
      success: true,
      message: 'Đăng nhập thành công',
      data: {
        user: user.toJSON(),
        token
      }
    });
  } catch (error) {
    console.error('Login error:', error);
    res.status(500).json({
      success: false,
      message: 'Lỗi server',
      error: error.message
    });
  }
};

// Lấy thông tin user hiện tại
exports.getProfile = async (req, res) => {
  try {
    res.json({
      success: true,
      data: req.user.toJSON()
    });
  } catch (error) {
    res.status(500).json({
      success: false,
      message: 'Lỗi server',
      error: error.message
    });
  }
};

// Cập nhật profile
exports.updateProfile = async (req, res) => {
  try {
    const { full_name, email, phone, address, bio } = req.body;
    const userId = req.user.id;

    console.log('Update profile request - userId:', userId);
    console.log('Body fields:', { full_name, email, phone, address, bio });
    console.log('Uploaded file:', req.file ? {
      fieldname: req.file.fieldname,
      originalname: req.file.originalname,
      filename: req.file.filename,
      size: req.file.size,
      mimetype: req.file.mimetype
    } : 'No file');

    const updateData = {};
    if (full_name) updateData.full_name = full_name;
    if (email) updateData.email = email;
    if (phone) updateData.phone = phone;
    if (address) updateData.address = address;
    if (bio) updateData.bio = bio;

    // Upload avatar nếu có
    if (req.file) {
      updateData.avatar_url = `/uploads/${req.file.filename}`;
      console.log('Avatar URL saved:', updateData.avatar_url);
    }

    await User.update(updateData, {
      where: { id: userId }
    });

    const updatedUser = await User.findByPk(userId);
    
    console.log('Profile updated successfully - avatar_url:', updatedUser.avatar_url);

    res.json({
      success: true,
      message: 'Cập nhật profile thành công',
      data: updatedUser.toJSON()
    });
  } catch (error) {
    console.error('Update profile error:', error);
    res.status(500).json({
      success: false,
      message: 'Lỗi server',
      error: error.message
    });
  }
};


