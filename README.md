# Ứng Dụng Trao Đổi Quần Áo Cũ

## Giới thiệu
Ứng dụng cho phép sinh viên đăng tải các món đồ thời trang cũ (quần áo, phụ kiện…) để trao đổi hoặc mua bán với nhau. Người dùng có thể đăng sản phẩm, xem giá, mô tả chi tiết, bình luận, hỏi giá, thương lượng và hẹn gặp trực tiếp để trao đổi.

## Tính năng chính

### 1. Đăng ký / Đăng nhập
- Tạo tài khoản, đăng nhập bằng email hoặc số điện thoại
- Quản lý hồ sơ cá nhân

### 2. Quản lý thông tin người dùng & bài đăng
- Cập nhật thông tin cá nhân
- Thêm, sửa, xóa các bài đăng sản phẩm

### 3. Đăng sản phẩm
- Thêm hình ảnh, mô tả chi tiết sản phẩm
- Nhập giá mong muốn hoặc để chế độ "trao đổi"
- Ghi chú tình trạng sản phẩm (mới, 90%, cũ…)

### 4. Tìm kiếm & Lọc
- Tìm kiếm theo tên sản phẩm, loại đồ
- Bộ lọc: theo giá, tình trạng, kích thước, thương hiệu…

### 5. Chat & tương tác người dùng
- Nhắn tin trực tiếp giữa người mua và người bán
- Hỏi giá, thương lượng, deal giá
- Hẹn lịch và địa điểm trao đổi

### 6. Bình luận dưới bài đăng
- Người dùng khác có thể hỏi thêm thông tin dưới bài

### 7. Đăng bài trao đổi / rao vặt
- Tạo các bài viết tìm đồ cần đổi, gợi ý trao đổi quần áo

### 8. Sản phẩm yêu thích
- Lưu lại các sản phẩm muốn theo dõi

### 9. Phân loại quần áo tự động
- Hệ thống tự nhận diện và phân loại sản phẩm theo ảnh (áo, quần, váy…)

## Công nghệ sử dụng

### Backend
- **Ngôn ngữ**: NodeJS
- **Framework**: Express.js
- **Database**: MySQL
- **ORM**: Sequelize
- **Authentication**: JWT (JSON Web Tokens)
- **File Upload**: Multer
- **Real-time Chat**: Socket.io

### Mobile
- **Ngôn ngữ**: Kotlin
- **Platform**: Android
- **Architecture**: MVVM
- **Network**: Retrofit
- **Image Loading**: Glide
- **Local Database**: Room

## Cấu trúc dự án

```
apktraodoiquanaocu/
├── backend/                 # Backend NodeJS
│   ├── src/
│   │   ├── config/         # Cấu hình database, JWT, etc.
│   │   ├── controllers/    # Business logic
│   │   ├── models/         # Database models
│   │   ├── routes/         # API routes
│   │   ├── middleware/     # Authentication, validation
│   │   ├── services/       # Business services
│   │   └── utils/          # Helper functions
│   ├── uploads/            # Upload files
│   └── package.json
│
└── mobile/                 # Android Kotlin App
    ├── app/
    │   └── src/
    │       └── main/
    │           ├── java/com/app/clothexchange/
    │           │   ├── ui/          # Activities, Fragments
    │           │   ├── viewmodel/   # ViewModels
    │           │   ├── model/       # Data models
    │           │   ├── repository/  # Data repositories
    │           │   ├── api/         # API service
    │           │   └── utils/       # Utilities
    │           └── res/             # Resources
    └── build.gradle
```

## Cài đặt

### Backend

1. Di chuyển vào thư mục backend:
```bash
cd backend
```

2. Cài đặt dependencies:
```bash
npm install
```

3. Tạo file `.env`:
```env
PORT=3000
DB_HOST=localhost
DB_USER=root
DB_PASSWORD=your_password
DB_NAME=cloth_exchange
JWT_SECRET=your_jwt_secret_key
```

4. Chạy migration database:
```bash
npm run migrate
```

5. Khởi động server:
```bash
npm start
```

### Mobile

1. Mở Android Studio
2. Mở thư mục `mobile/`
3. Đợi Gradle sync hoàn tất
4. Cập nhật API URL trong `app/src/main/java/com/app/clothexchange/api/ApiConfig.kt`
5. Build và chạy ứng dụng

## API Endpoints

### Authentication
- `POST /api/auth/register` - Đăng ký tài khoản
- `POST /api/auth/login` - Đăng nhập
- `POST /api/auth/verify-phone` - Xác thực số điện thoại

### Users
- `GET /api/users/profile` - Lấy thông tin profile
- `PUT /api/users/profile` - Cập nhật profile
- `GET /api/users/:id` - Lấy thông tin user khác

### Products
- `GET /api/products` - Lấy danh sách sản phẩm
- `GET /api/products/:id` - Chi tiết sản phẩm
- `POST /api/products` - Tạo sản phẩm mới
- `PUT /api/products/:id` - Cập nhật sản phẩm
- `DELETE /api/products/:id` - Xóa sản phẩm
- `GET /api/products/search` - Tìm kiếm sản phẩm

### Comments
- `GET /api/products/:id/comments` - Lấy bình luận
- `POST /api/products/:id/comments` - Thêm bình luận
- `DELETE /api/comments/:id` - Xóa bình luận

### Favorites
- `GET /api/favorites` - Lấy danh sách yêu thích
- `POST /api/favorites/:productId` - Thêm vào yêu thích
- `DELETE /api/favorites/:productId` - Xóa khỏi yêu thích

### Chat
- `GET /api/chats` - Lấy danh sách cuộc trò chuyện
- `GET /api/chats/:id/messages` - Lấy tin nhắn
- `POST /api/chats/:id/messages` - Gửi tin nhắn

## Database Schema

Xem file `backend/database/schema.sql` để biết chi tiết về cấu trúc database.

## Đóng góp

Mọi đóng góp đều được hoan nghênh! Vui lòng tạo Pull Request hoặc Issue.

## License

MIT License


