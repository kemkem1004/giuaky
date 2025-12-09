# ✅ Firebase Setup Checklist

## 📋 Danh Sách Kiểm Tra

### 🔐 Authentication
- [ ] Email/Password đã bật
- [ ] (Tùy chọn) Google Sign-In đã bật
- [ ] (Tùy chọn) Facebook Sign-In đã bật

### 💾 Collections Cần Tạo (14 collections)

**Core Collections:**
- [ ] `users` - Thông tin người dùng
- [ ] `products` - Sản phẩm
- [ ] `product_variants` - Biến thể sản phẩm (SKU)
- [ ] `cart` - Giỏ hàng
- [ ] `orders` - Đơn hàng
- [ ] `addresses` - Địa chỉ giao hàng

**Additional Collections:**
- [ ] `coupons` - Mã giảm giá
- [ ] `coupon_usage` - Lịch sử sử dụng coupon
- [ ] `reviews` - Đánh giá sản phẩm
- [ ] `favorites` - Yêu thích
- [ ] `order_cancellations` - Hủy đơn
- [ ] `returns` - Đổi/trả hàng
- [ ] `notifications` - Thông báo
- [ ] `messages` - Tin nhắn

### 🔒 Security Rules
- [ ] Security Rules đã cấu hình
- [ ] Rules đã được Publish

### 📑 Indexes
- [ ] Indexes đã tạo (hoặc sẽ tạo khi Firestore yêu cầu)

### 👤 Admin User
- [ ] Admin user đã tạo trong Authentication
- [ ] Document admin đã tạo trong collection `users` với `role: "admin"`

### 📥 Configuration
- [ ] File `google-services.json` đã có trong project
- [ ] Firebase đã được khởi tạo trong app

---

## 🚀 Quick Start - Tạo Collections Nhanh

### Cách 1: Tạo thủ công trong Firebase Console
1. Vào **Firestore Database** → **Data**
2. Click **"Start collection"**
3. Nhập Collection ID
4. Tạo document đầu tiên với các fields cần thiết

### Cách 2: Tạo tự động từ app
- Collections sẽ được tạo tự động khi app thêm document đầu tiên
- Chỉ cần đảm bảo Security Rules cho phép

---

## 📝 Sample Data để Test

### Tạo Product mẫu:
```json
Collection: products
Document ID: Auto-ID
Fields:
{
  "name": "Áo thun nam cổ tròn",
  "price": 250000,
  "category": "Men",
  "type": "Áo thun",
  "brand": "Nike",
  "material": "Cotton",
  "description": "Áo thun chất lượng cao",
  "sizes": ["S", "M", "L", "XL"],
  "colors": ["Black", "White"],
  "stock": 100,
  "rating": 0,
  "reviewCount": 0,
  "hasVariants": false,
  "isActive": true,
  "createdAt": [timestamp],
  "updatedAt": [timestamp]
}
```

### Tạo Admin User:
```json
Collection: users
Document ID: [UID từ Authentication]
Fields:
{
  "email": "admin@example.com",
  "name": "Admin",
  "role": "admin",
  "isBlocked": false,
  "createdAt": [timestamp]
}
```

---

## ⚠️ Lưu Ý

1. **Test Mode**: Database ban đầu ở test mode, nhớ cấu hình Security Rules!
2. **Timestamps**: Dùng Timestamp type, không dùng String
3. **Document IDs**: 
   - `users`: Dùng Firebase Auth UID
   - Khác: Có thể dùng Auto-ID

---

## 📚 Xem Chi Tiết

Xem file `FIREBASE_SETUP_GUIDE.md` để có hướng dẫn đầy đủ!

