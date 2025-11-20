const express = require('express');
const cors = require('cors');
const helmet = require('helmet');
const compression = require('compression');
const morgan = require('morgan');
const path = require('path');
require('dotenv').config();

const { sequelize, testConnection } = require('./config/database');
const routes = require('./routes');

const app = express();
const PORT = process.env.PORT || 3000;

// Middleware
app.use(helmet());
app.use(cors());
app.use(compression());
app.use(morgan('dev'));
app.use(express.json());
app.use(express.urlencoded({ extended: true }));

// Serve static files (uploads)
app.use('/uploads', express.static(path.join(__dirname, '../uploads')));

// API routes
app.use('/api', routes);

// Root endpoint
app.get('/', (req, res) => {
  res.json({
    success: true,
    message: 'Cloth Exchange API Server',
    version: '1.0.0',
    endpoints: {
      health: '/api/health',
      auth: '/api/auth/*',
      products: '/api/products/*',
      categories: '/api/categories',
      favorites: '/api/favorites/*',
      chats: '/api/chats/*',
      comments: '/api/products/:id/comments'
    }
  });
});

// 404 handler
app.use((req, res) => {
  res.status(404).json({
    success: false,
    message: 'Endpoint không tồn tại'
  });
});

// Error handler
app.use((err, req, res, next) => {
  console.error('Error:', err);
  res.status(err.status || 500).json({
    success: false,
    message: err.message || 'Lỗi server',
    error: process.env.NODE_ENV === 'development' ? err : {}
  });
});

// Khởi động server
const startServer = async () => {
  try {
    // Test database connection
    await testConnection();

    // Sync models (chỉ trong development, production nên dùng migration)
    if (process.env.NODE_ENV === 'development') {
      await sequelize.sync({ alter: false });
      console.log('✅ Database models đã đồng bộ!');
    }

    // Start listening
    app.listen(PORT, () => {
      console.log(`
╔══════════════════════════════════════════════════╗
║  🚀 Server đang chạy tại http://localhost:${PORT}  ║
║  📚 Môi trường: ${process.env.NODE_ENV || 'development'}                   ║
║  ⏰ Thời gian: ${new Date().toLocaleString('vi-VN')}       ║
╚══════════════════════════════════════════════════╝
      `);
    });
  } catch (error) {
    console.error('❌ Không thể khởi động server:', error);
    process.exit(1);
  }
};

startServer();

module.exports = app;


