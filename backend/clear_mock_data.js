const db = require('./src/models');
const { Product, ProductImage } = db;
const sequelize = db.sequelize;

async function clearMockData() {
  try {
    // Kết nối database
    await sequelize.authenticate();
    console.log('✅ Kết nối database thành công');
    
    // Xóa tất cả product images trước
    const deletedImages = await ProductImage.destroy({ where: {} });
    console.log(`✅ Đã xóa ${deletedImages} product images`);
    
    // Xóa tất cả products
    const deletedProducts = await Product.destroy({ where: {} });
    console.log(`✅ Đã xóa ${deletedProducts} products`);
    
    console.log('🎉 Hoàn tất xóa toàn bộ mock data sản phẩm!');
    process.exit(0);
  } catch (error) {
    console.error('❌ Lỗi khi xóa mock data:', error);
    process.exit(1);
  }
}

clearMockData();
