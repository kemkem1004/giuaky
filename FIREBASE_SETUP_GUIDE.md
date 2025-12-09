# 🔥 Hướng Dẫn Thiết Lập Firebase - E-Commerce App

## 📋 Tổng Quan

Tài liệu này hướng dẫn chi tiết cách thiết lập Firebase Firestore cho ứng dụng bán quần áo của bạn.

---

## 🚀 Bước 1: Tạo Firebase Project

1. Truy cập [Firebase Console](https://console.firebase.google.com/)
2. Click **"Add project"** hoặc **"Tạo dự án"**
3. Nhập tên project: `thigiuaki` (hoặc tên bạn muốn)
4. Bật **Google Analytics** (tùy chọn)
5. Click **"Create project"**

---

## 🔐 Bước 2: Thiết Lập Authentication

### 2.1. Bật Email/Password Authentication

1. Vào **Authentication** → **Sign-in method**
2. Click **Email/Password**
3. Bật **Enable** cho Email/Password
4. Click **Save**

### 2.2. (Tùy chọn) Bật Social Login

**Google Sign-In:**
1. Click **Google**
2. Bật **Enable**
3. Chọn project email
4. Click **Save**

**Facebook Sign-In:**
1. Click **Facebook**
2. Bật **Enable**
3. Nhập App ID và App Secret từ Facebook Developer
4. Click **Save**

---

## 💾 Bước 3: Tạo Firestore Database

1. Vào **Firestore Database**
2. Click **"Create database"**
3. Chọn **"Start in test mode"** (sẽ cấu hình security rules sau)
4. Chọn location: **asia-southeast1** (Singapore) hoặc gần nhất
5. Click **"Enable"**

---

## 📊 Bước 4: Tạo Collections

Tạo các collections sau trong Firestore:

### 4.1. Collection: `users`

**Document Structure:**
```json
{
  "email": "user@example.com",
  "name": "Tên người dùng",
  "phone": "0123456789",
  "role": "customer", // hoặc "admin"
  "avatarUrl": "",
  "isBlocked": false,
  "socialProviders": [],
  "createdAt": [timestamp],
  "updatedAt": [timestamp]
}
```

**Cách tạo:**
1. Click **"Start collection"**
2. Collection ID: `users`
3. Document ID: Sử dụng **Auto-ID**
4. Thêm các fields như trên
5. Click **"Save"**

---

### 4.2. Collection: `products`

**Document Structure:**
```json
{
  "name": "Áo thun nam",
  "price": 250000,
  "type": "Áo thun",
  "category": "Men",
  "subCategory": "T-Shirts",
  "brand": "Nike",
  "material": "Cotton",
  "imageUrl": "https://...",
  "images": ["https://...", "https://..."],
  "description": "Mô tả sản phẩm",
  "sizes": ["S", "M", "L", "XL"],
  "colors": ["Black", "White", "Blue"],
  "stock": 100,
  "rating": 4.5,
  "reviewCount": 10,
  "hasVariants": false,
  "tags": ["new", "sale"],
  "isActive": true,
  "createdAt": [timestamp],
  "updatedAt": [timestamp]
}
```

---

### 4.3. Collection: `product_variants`

**Document Structure:**
```json
{
  "productId": "product_id_here",
  "size": "M",
  "color": "Black",
  "sku": "PROD001-M-BLK",
  "stock": 25,
  "price": 250000,
  "imageUrl": "",
  "isActive": true,
  "reorderPoint": 10,
  "createdAt": [timestamp],
  "updatedAt": [timestamp]
}
```

**Lưu ý:** Tạo variant cho mỗi tổ hợp size + color của sản phẩm.

---

### 4.4. Collection: `cart`

**Document Structure:**
```json
{
  "userId": "user_id_from_auth",
  "productId": "product_id",
  "productName": "Áo thun nam",
  "productImageUrl": "https://...",
  "price": 250000,
  "quantity": 2,
  "selectedSize": "M",
  "selectedColor": "Black",
  "createdAt": [timestamp]
}
```

---

### 4.5. Collection: `orders`

**Document Structure:**
```json
{
  "userId": "user_id",
  "items": [
    {
      "productId": "prod_id",
      "productName": "Áo thun",
      "productImageUrl": "https://...",
      "price": 250000,
      "quantity": 1,
      "selectedSize": "M",
      "selectedColor": "Black"
    }
  ],
  "subtotal": 250000,
  "shippingCost": 30000,
  "tax": 25000,
  "discount": 0,
  "couponCode": "",
  "totalAmount": 305000,
  "shippingAddress": {
    "fullName": "Nguyễn Văn A",
    "phone": "0123456789",
    "street": "123 Đường ABC",
    "city": "Hà Nội",
    "district": "Quận 1",
    "ward": "Phường 1"
  },
  "deliveryType": "home_delivery",
  "pickupTime": null,
  "orderNotes": "",
  "status": "pending",
  "isProcessed": false,
  "paymentMethod": "cash",
  "paymentStatus": "pending",
  "trackingNumber": "",
  "canCancel": true,
  "canReturn": false,
  "createdAt": [timestamp],
  "orderDate": "01/01/2024 10:00"
}
```

---

### 4.6. Collection: `addresses`

**Document Structure:**
```json
{
  "userId": "user_id",
  "fullName": "Nguyễn Văn A",
  "phone": "0123456789",
  "street": "123 Đường ABC",
  "city": "Hà Nội",
  "district": "Quận 1",
  "ward": "Phường 1",
  "isDefault": true,
  "createdAt": [timestamp]
}
```

---

### 4.7. Collection: `coupons`

**Document Structure:**
```json
{
  "code": "SAVE20",
  "type": "percentage",
  "value": 20,
  "minimumOrderValue": 500000,
  "maximumDiscount": 100000,
  "validFrom": [timestamp],
  "validUntil": [timestamp],
  "usageLimit": 100,
  "usageCount": 0,
  "perUserLimit": 1,
  "isActive": true,
  "applicableCategories": [],
  "description": "Giảm 20% cho đơn hàng trên 500k"
}
```

---

### 4.8. Collection: `coupon_usage`

**Document Structure:**
```json
{
  "couponId": "coupon_id",
  "userId": "user_id",
  "orderId": "order_id",
  "usedAt": [timestamp]
}
```

---

### 4.9. Collection: `reviews`

**Document Structure:**
```json
{
  "productId": "product_id",
  "userId": "user_id",
  "userName": "Tên người dùng",
  "orderId": "order_id",
  "rating": 5,
  "comment": "Sản phẩm rất tốt!",
  "adminReply": "",
  "adminReplyAt": null,
  "createdAt": [timestamp],
  "isEligible": true
}
```

---

### 4.10. Collection: `favorites`

**Document Structure:**
```json
{
  "userId": "user_id",
  "productId": "product_id",
  "addedAt": [timestamp]
}
```

---

### 4.11. Collection: `order_cancellations`

**Document Structure:**
```json
{
  "orderId": "order_id",
  "userId": "user_id",
  "reason": "Không cần nữa",
  "status": "pending",
  "requestedAt": [timestamp],
  "processedAt": null,
  "processedBy": "",
  "adminNotes": ""
}
```

---

### 4.12. Collection: `returns`

**Document Structure:**
```json
{
  "orderId": "order_id",
  "userId": "user_id",
  "items": [
    {
      "orderItemId": "item_id",
      "productId": "product_id",
      "productName": "Áo thun",
      "quantity": 1,
      "size": "M",
      "color": "Black"
    }
  ],
  "reason": "Sản phẩm không đúng size",
  "type": "return",
  "exchangeProductId": "",
  "status": "pending",
  "requestedAt": [timestamp],
  "refundAmount": 0
}
```

---

### 4.13. Collection: `notifications`

**Document Structure:**
```json
{
  "userId": "user_id",
  "type": "order_update",
  "title": "Đơn hàng đã được xác nhận",
  "message": "Đơn hàng #12345 của bạn đã được xác nhận",
  "data": {
    "orderId": "order_id"
  },
  "isRead": false,
  "createdAt": [timestamp]
}
```

---

### 4.14. Collection: `messages`

**Document Structure:**
```json
{
  "orderId": "order_id",
  "senderId": "user_id",
  "senderRole": "customer",
  "receiverId": "admin_id",
  "receiverRole": "admin",
  "message": "Khi nào đơn hàng được giao?",
  "isRead": false,
  "createdAt": [timestamp]
}
```

---

## 🔒 Bước 5: Cấu Hình Security Rules

1. Vào **Firestore Database** → **Rules**
2. Thay thế rules mặc định bằng code sau:

```javascript
rules_version = '2';
service cloud.firestore {
  match /databases/{database}/documents {
    
    // Helper function to check if user is admin
    function isAdmin() {
      return request.auth != null && 
             get(/databases/$(database)/documents/users/$(request.auth.uid)).data.role == 'admin';
    }
    
    // Helper function to check if user owns the resource
    function isOwner(userId) {
      return request.auth != null && request.auth.uid == userId;
    }
    
    // Users collection
    match /users/{userId} {
      allow read: if request.auth != null;
      allow create: if request.auth != null && request.auth.uid == userId;
      allow update: if request.auth != null && 
        (request.auth.uid == userId || isAdmin());
      allow delete: if isAdmin();
    }
    
    // Products collection
    match /products/{productId} {
      allow read: if request.auth != null;
      allow create, update, delete: if isAdmin();
    }
    
    // Product variants collection
    match /product_variants/{variantId} {
      allow read: if request.auth != null;
      allow create, update, delete: if isAdmin();
    }
    
    // Cart collection
    match /cart/{cartId} {
      allow read, write: if request.auth != null && 
        resource.data.userId == request.auth.uid;
      allow create: if request.auth != null && 
        request.resource.data.userId == request.auth.uid;
    }
    
    // Orders collection
    match /orders/{orderId} {
      allow read: if request.auth != null && 
        (resource.data.userId == request.auth.uid || isAdmin());
      allow create: if request.auth != null && 
        request.resource.data.userId == request.auth.uid;
      allow update: if isAdmin() || 
        (request.auth != null && resource.data.userId == request.auth.uid && 
         request.resource.data.status == resource.data.status); // Users can only update status if unchanged
    }
    
    // Addresses collection
    match /addresses/{addressId} {
      allow read, write: if request.auth != null && 
        resource.data.userId == request.auth.uid;
      allow create: if request.auth != null && 
        request.resource.data.userId == request.auth.uid;
    }
    
    // Coupons collection
    match /coupons/{couponId} {
      allow read: if request.auth != null;
      allow write: if isAdmin();
    }
    
    // Coupon usage collection
    match /coupon_usage/{usageId} {
      allow read: if request.auth != null && 
        (resource.data.userId == request.auth.uid || isAdmin());
      allow create: if request.auth != null && 
        request.resource.data.userId == request.auth.uid;
    }
    
    // Reviews collection
    match /reviews/{reviewId} {
      allow read: if request.auth != null;
      allow create: if request.auth != null && 
        request.resource.data.userId == request.auth.uid;
      allow update: if request.auth != null && 
        (resource.data.userId == request.auth.uid || isAdmin());
    }
    
    // Favorites collection
    match /favorites/{favoriteId} {
      allow read, write: if request.auth != null && 
        resource.data.userId == request.auth.uid;
      allow create: if request.auth != null && 
        request.resource.data.userId == request.auth.uid;
    }
    
    // Order cancellations collection
    match /order_cancellations/{cancellationId} {
      allow read: if request.auth != null && 
        (resource.data.userId == request.auth.uid || isAdmin());
      allow create: if request.auth != null && 
        request.resource.data.userId == request.auth.uid;
      allow update: if isAdmin();
    }
    
    // Returns collection
    match /returns/{returnId} {
      allow read: if request.auth != null && 
        (resource.data.userId == request.auth.uid || isAdmin());
      allow create: if request.auth != null && 
        request.resource.data.userId == request.auth.uid;
      allow update: if isAdmin();
    }
    
    // Notifications collection
    match /notifications/{notificationId} {
      allow read, update: if request.auth != null && 
        (resource.data.userId == request.auth.uid || resource.data.userId == null);
      allow create: if isAdmin() || 
        (request.auth != null && request.resource.data.userId == request.auth.uid);
    }
    
    // Messages collection
    match /messages/{messageId} {
      allow read: if request.auth != null && 
        (resource.data.senderId == request.auth.uid || 
         resource.data.receiverId == request.auth.uid);
      allow create: if request.auth != null && 
        (request.resource.data.senderId == request.auth.uid);
      allow update: if request.auth != null && 
        (resource.data.receiverId == request.auth.uid);
    }
  }
}
```

3. Click **"Publish"**

---

## 📑 Bước 6: Tạo Indexes

Firestore sẽ tự động yêu cầu tạo indexes khi bạn chạy queries phức tạp. Hoặc bạn có thể tạo trước:

### Indexes cần thiết:

1. **product_variants**
   - `productId` (Ascending)
   - `isActive` (Ascending)
   - `stock` (Ascending)

2. **orders**
   - `userId` (Ascending) + `createdAt` (Descending)
   - `status` (Ascending) + `createdAt` (Descending)

3. **coupons**
   - `code` (Ascending) + `isActive` (Ascending)
   - `validUntil` (Ascending) + `isActive` (Ascending)

4. **reviews**
   - `productId` (Ascending) + `createdAt` (Descending)
   - `userId` (Ascending) + `createdAt` (Descending)

5. **messages**
   - `orderId` (Ascending) + `createdAt` (Ascending)

6. **notifications**
   - `userId` (Ascending) + `isRead` (Ascending) + `createdAt` (Descending)

**Cách tạo index:**
1. Vào **Firestore Database** → **Indexes**
2. Click **"Create Index"**
3. Chọn collection và fields
4. Click **"Create"**

---

## 👤 Bước 7: Tạo Admin User

1. Vào **Authentication** → **Users**
2. Click **"Add user"**
3. Nhập email và password cho admin
4. Vào **Firestore Database** → **Data**
5. Tạo document trong collection `users` với:
   - Document ID: UID của user vừa tạo (copy từ Authentication)
   - Fields:
     - `email`: email admin
     - `name`: "Admin"
     - `role`: "admin"
     - `isBlocked`: false

---

## ✅ Checklist Hoàn Thành

- [ ] Firebase project đã tạo
- [ ] Authentication đã bật (Email/Password)
- [ ] Firestore Database đã tạo
- [ ] Tất cả 14 collections đã tạo
- [ ] Security rules đã cấu hình
- [ ] Indexes đã tạo (hoặc sẽ tạo khi cần)
- [ ] Admin user đã tạo
- [ ] File `google-services.json` đã download và thêm vào project

---

## 📥 Bước 8: Download google-services.json

1. Vào **Project Settings** (⚙️)
2. Scroll xuống **"Your apps"**
3. Click icon Android
4. Nhập package name: `com.example.thigiuaki`
5. Click **"Register app"**
6. Download `google-services.json`
7. Copy file vào thư mục `app/` trong Android project

---

## 🎯 Lưu Ý Quan Trọng

1. **Test Mode**: Ban đầu database ở test mode, chỉ cho phép đọc/ghi trong 30 ngày. Nhớ cấu hình Security Rules!

2. **Timestamps**: Sử dụng `Timestamp` type trong Firestore, không dùng String cho dates.

3. **Document IDs**: 
   - `users`: Sử dụng Firebase Auth UID
   - Các collection khác: Có thể dùng Auto-ID

4. **Backup**: Nên backup database định kỳ.

5. **Quotas**: Chú ý giới hạn reads/writes của Firebase free tier.

---

## 🆘 Troubleshooting

**Lỗi Permission Denied:**
- Kiểm tra Security Rules
- Đảm bảo user đã đăng nhập
- Kiểm tra role của user

**Lỗi Missing Index:**
- Firestore sẽ hiển thị link để tạo index
- Click link và tạo index

**Lỗi Collection không tồn tại:**
- Collections được tạo tự động khi có document đầu tiên
- Hoặc tạo thủ công trong Firebase Console

---

## 📚 Tài Liệu Tham Khảo

- [Firebase Documentation](https://firebase.google.com/docs)
- [Firestore Security Rules](https://firebase.google.com/docs/firestore/security/get-started)
- [Firebase Authentication](https://firebase.google.com/docs/auth)

