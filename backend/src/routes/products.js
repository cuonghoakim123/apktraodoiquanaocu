const express = require('express');
const router = express.Router();
const productController = require('../controllers/productController');
const { authenticate } = require('../middleware/auth');
const { productValidation, validate } = require('../middleware/validator');
const upload = require('../middleware/upload');

// Lấy danh sách sản phẩm (public)
router.get('/', productController.getProducts);

// Lấy chi tiết sản phẩm (public)
router.get('/:id', productController.getProductById);

// Tạo sản phẩm mới (yêu cầu authentication)
router.post(
  '/',
  authenticate,
  upload.array('images', 5),
  productValidation,
  validate,
  productController.createProduct
);

// Cập nhật sản phẩm (yêu cầu authentication)
router.put(
  '/:id',
  authenticate,
  upload.array('images', 5),
  productController.updateProduct
);

// Xóa sản phẩm (yêu cầu authentication)
router.delete('/:id', authenticate, productController.deleteProduct);

module.exports = router;


