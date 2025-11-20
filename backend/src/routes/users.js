const express = require('express');
const router = express.Router();
const userController = require('../controllers/userController');
const { authenticate } = require('../middleware/auth');

// Public routes
router.get('/:id', userController.getUserById);
router.get('/:id/products', userController.getUserProducts);

// Protected routes
router.get('/me/stats', authenticate, userController.getUserStats);

module.exports = router;












