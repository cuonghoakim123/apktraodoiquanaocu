const User = require('./User');
const Category = require('./Category');
const Product = require('./Product');
const ProductImage = require('./ProductImage');
const Comment = require('./Comment');
const Favorite = require('./Favorite');
const Conversation = require('./Conversation');
const Message = require('./Message');
const Order = require('./Order');

// Define relationships

// User - Product (1-n)
User.hasMany(Product, { foreignKey: 'user_id', as: 'products' });
Product.belongsTo(User, { foreignKey: 'user_id', as: 'user' });

// Category - Product (1-n)
Category.hasMany(Product, { foreignKey: 'category_id', as: 'products' });
Product.belongsTo(Category, { foreignKey: 'category_id', as: 'category' });

// Product - ProductImage (1-n)
Product.hasMany(ProductImage, { foreignKey: 'product_id', as: 'images' });
ProductImage.belongsTo(Product, { foreignKey: 'product_id', as: 'product' });

// Product - Comment (1-n)
Product.hasMany(Comment, { foreignKey: 'product_id', as: 'comments' });
Comment.belongsTo(Product, { foreignKey: 'product_id', as: 'product' });

// User - Comment (1-n)
User.hasMany(Comment, { foreignKey: 'user_id', as: 'comments' });
Comment.belongsTo(User, { foreignKey: 'user_id', as: 'user' });

// Comment - Comment (self-referencing for replies)
Comment.hasMany(Comment, { foreignKey: 'parent_id', as: 'replies' });
Comment.belongsTo(Comment, { foreignKey: 'parent_id', as: 'parent' });

// User - Favorite - Product (n-m through Favorite)
User.hasMany(Favorite, { foreignKey: 'user_id', as: 'favorites' });
Favorite.belongsTo(User, { foreignKey: 'user_id', as: 'user' });

Product.hasMany(Favorite, { foreignKey: 'product_id', as: 'favorites' });
Favorite.belongsTo(Product, { foreignKey: 'product_id', as: 'product' });

// User - Conversation (2 users per conversation)
User.hasMany(Conversation, { foreignKey: 'user1_id', as: 'conversations_as_user1' });
User.hasMany(Conversation, { foreignKey: 'user2_id', as: 'conversations_as_user2' });
Conversation.belongsTo(User, { foreignKey: 'user1_id', as: 'user1' });
Conversation.belongsTo(User, { foreignKey: 'user2_id', as: 'user2' });

// Conversation - Message (1-n)
Conversation.hasMany(Message, { foreignKey: 'conversation_id', as: 'messages' });
Message.belongsTo(Conversation, { foreignKey: 'conversation_id', as: 'conversation' });

// User - Message (1-n)
User.hasMany(Message, { foreignKey: 'sender_id', as: 'sent_messages' });
Message.belongsTo(User, { foreignKey: 'sender_id', as: 'sender' });

// User - Order (as buyer)
User.hasMany(Order, { foreignKey: 'buyer_id', as: 'buyer_orders' });
Order.belongsTo(User, { foreignKey: 'buyer_id', as: 'buyer' });

// User - Order (as seller)
User.hasMany(Order, { foreignKey: 'seller_id', as: 'seller_orders' });
Order.belongsTo(User, { foreignKey: 'seller_id', as: 'seller' });

// Product - Order (1-n)
Product.hasMany(Order, { foreignKey: 'product_id', as: 'orders' });
Order.belongsTo(Product, { foreignKey: 'product_id', as: 'product' });

module.exports = {
  User,
  Category,
  Product,
  ProductImage,
  Comment,
  Favorite,
  Conversation,
  Message,
  Order
};


