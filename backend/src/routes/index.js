const express = require('express');
const router = express.Router();

const authRoutes = require('./auth');
const productRoutes = require('./products');
const commentRoutes = require('./comments');
const favoriteRoutes = require('./favorites');
const chatRoutes = require('./chats');
const categoryRoutes = require('./categories');
const userRoutes = require('./users');
const notificationRoutes = require('./notifications');
const orderRoutes = require('./orders');

// API routes
router.use('/auth', authRoutes);
router.use('/products', productRoutes);
router.use('/api', commentRoutes); // /api/products/:id/comments
router.use('/favorites', favoriteRoutes);
router.use('/chats', chatRoutes);
router.use('/categories', categoryRoutes);
router.use('/users', userRoutes);
router.use('/notifications', notificationRoutes);
router.use('/orders', orderRoutes);

// Health check
router.get('/health', (req, res) => {
  res.json({
    success: true,
    message: 'API is running',
    timestamp: new Date().toISOString()
  });
});

module.exports = router;

