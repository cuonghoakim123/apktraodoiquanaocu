# Backend API - Trao Đổi Quần Áo Cũ

## Cấu trúc thư mục

```
backend/
├── src/
│   ├── config/           # Cấu hình database, JWT
│   ├── controllers/      # Business logic
│   ├── models/           # Sequelize models
│   ├── routes/           # API routes
│   ├── middleware/       # Auth, validation, upload
│   ├── database/         # Migration scripts
│   ├── socket.js         # Socket.io configuration
│   └── server.js         # Entry point
├── uploads/              # Upload files
├── .env.example          # Environment variables template
└── package.json
```

## Công nghệ sử dụng

- **Express.js** - Web framework
- **Sequelize** - ORM cho MySQL
- **MySQL2** - MySQL driver
- **JWT** - Authentication
- **Bcrypt** - Password hashing
- **Multer** - File upload
- **Socket.io** - Real-time chat
- **Express-validator** - Input validation
- **Helmet** - Security headers
- **Morgan** - HTTP logger
- **Compression** - Response compression

## API Endpoints

### Health Check
- `GET /api/health` - Kiểm tra server

### Authentication
- `POST /api/auth/register` - Đăng ký
- `POST /api/auth/login` - Đăng nhập
- `GET /api/auth/profile` - Lấy profile (auth)
- `PUT /api/auth/profile` - Cập nhật profile (auth)

### Products
- `GET /api/products` - Danh sách sản phẩm
- `GET /api/products/:id` - Chi tiết sản phẩm
- `POST /api/products` - Tạo sản phẩm (auth)
- `PUT /api/products/:id` - Cập nhật sản phẩm (auth)
- `DELETE /api/products/:id` - Xóa sản phẩm (auth)

### Categories
- `GET /api/categories` - Danh sách danh mục

### Comments
- `GET /api/api/products/:productId/comments` - Lấy bình luận
- `POST /api/api/products/:productId/comments` - Thêm bình luận (auth)
- `DELETE /api/api/comments/:id` - Xóa bình luận (auth)

### Favorites
- `GET /api/favorites` - Danh sách yêu thích (auth)
- `POST /api/favorites/:productId` - Thêm yêu thích (auth)
- `DELETE /api/favorites/:productId` - Xóa yêu thích (auth)

### Chat
- `GET /api/chats` - Danh sách cuộc trò chuyện (auth)
- `POST /api/chats` - Tạo/lấy cuộc trò chuyện (auth)
- `GET /api/chats/:id/messages` - Lấy tin nhắn (auth)
- `POST /api/chats/:id/messages` - Gửi tin nhắn (auth)

## Environment Variables

```env
PORT=3000
NODE_ENV=development

DB_HOST=localhost
DB_PORT=3306
DB_USER=root
DB_PASSWORD=your_password
DB_NAME=cloth_exchange

JWT_SECRET=your_jwt_secret_key
JWT_EXPIRE=7d

MAX_FILE_SIZE=5242880
UPLOAD_PATH=uploads/
```

## Chạy Development

```bash
npm run dev
```

## Chạy Production

```bash
npm start
```

## Migration Database

```bash
npm run migrate
```












