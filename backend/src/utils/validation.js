// Validation utility functions

exports.isValidEmail = (email) => {
  const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
  return emailRegex.test(email);
};

exports.isValidPhone = (phone) => {
  const phoneRegex = /^[0-9]{10,11}$/;
  return phoneRegex.test(phone);
};

exports.isValidPassword = (password) => {
  return password && password.length >= 6;
};

exports.sanitizeInput = (input) => {
  if (typeof input !== 'string') return input;
  return input.trim().replace(/[<>]/g, '');
};

exports.isValidPrice = (price) => {
  return !isNaN(price) && parseFloat(price) >= 0;
};

exports.isValidConditionStatus = (status) => {
  const validStatuses = ['new', 'like_new', '90%', '80%', 'old'];
  return validStatuses.includes(status);
};

exports.isValidProductStatus = (status) => {
  const validStatuses = ['available', 'sold', 'exchanged', 'reserved'];
  return validStatuses.includes(status);
};












