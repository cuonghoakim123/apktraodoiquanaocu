const mysql = require('mysql2/promise');

async function addComments() {
    try {
        const connection = await mysql.createConnection({
            host: 'localhost',
            user: 'root',
            password: '',
            database: 'cloth_exchange'
        });

        const comments = [
            [1, 1, 'Sản phẩm này còn không bạn?', null],
            [1, 2, 'Giá này có thương lượng được không?', null],
            [1, 1, 'Mình có thể đến xem hàng trực tiếp được không?', null],
            [1, 2, 'Bạn ơi cho mình hỏi tình trạng thế nào?', null]
        ];

        for (const [productId, userId, content, parentId] of comments) {
            await connection.execute(
                'INSERT INTO comments (product_id, user_id, content, parent_id, created_at, updated_at) VALUES (?, ?, ?, ?, NOW(), NOW())',
                [productId, userId, content, parentId]
            );
        }

        console.log('✅ Đã thêm ' + comments.length + ' comment mẫu!');
        await connection.end();
    } catch (error) {
        console.error('❌ Lỗi:', error.message);
        process.exit(1);
    }
}

addComments();
