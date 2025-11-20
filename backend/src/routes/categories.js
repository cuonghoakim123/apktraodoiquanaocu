const express = require('express');
const router = express.Router();
const categoryController = require('../controllers/categoryController');

// Lấy danh sách danh mục (public)
router.get('/', categoryController.getCategories);

module.exports = router;


