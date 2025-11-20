const { body, validationResult } = require('express-validator');

// Middleware để kiểm tra validation errors
const validate = (req, res, next) => {
  const errors = validationResult(req);
  if (!errors.isEmpty()) {
    return res.status(400).json({
      success: false,
      message: 'Dữ liệu không hợp lệ',
      errors: errors.array()
    });
  }
  next();
};

// Validation rules cho đăng ký
const registerValidation = [
  body('full_name')
    .trim()
    .notEmpty().withMessage('Họ tên không được để trống')
    .isLength({ min: 2 }).withMessage('Họ tên phải có ít nhất 2 ký tự'),
  body('email')
    .optional()
    .isEmail().withMessage('Email không hợp lệ'),
  body('phone')
    .optional()
    .matches(/^[0-9]{10,11}$/).withMessage('Số điện thoại không hợp lệ'),
  body('password')
    .isLength({ min: 6 }).withMessage('Mật khẩu phải có ít nhất 6 ký tự')
];

// Validation rules cho đăng nhập
const loginValidation = [
  body('email_or_phone')
    .notEmpty().withMessage('Email hoặc số điện thoại không được để trống'),
  body('password')
    .notEmpty().withMessage('Mật khẩu không được để trống')
];

// Validation rules cho tạo sản phẩm
const productValidation = [
  body('title')
    .trim()
    .notEmpty().withMessage('Tiêu đề không được để trống')
    .isLength({ min: 3 }).withMessage('Tiêu đề phải có ít nhất 3 ký tự'),
  body('description')
    .optional()
    .trim(),
  body('price')
    .optional({ checkFalsy: true })
    .custom((value) => {
      if (value === '' || value === null || value === undefined) return true;
      const num = parseFloat(value);
      if (isNaN(num) || num < 0) throw new Error('Giá phải là số dương');
      return true;
    }),
  body('category_id')
    .optional({ checkFalsy: true })
    .custom((value) => {
      if (value === '' || value === null || value === undefined) return true;
      const num = parseInt(value);
      if (isNaN(num)) throw new Error('ID danh mục không hợp lệ');
      return true;
    }),
  body('condition_status')
    .optional()
    .isIn(['new', 'like_new', '90%', '80%', 'old']).withMessage('Tình trạng không hợp lệ')
];

module.exports = {
  validate,
  registerValidation,
  loginValidation,
  productValidation
};












