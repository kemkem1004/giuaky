# 📋 Chi Tiết Fields Cho Từng Collection - Firebase

## Hướng Dẫn Sử Dụng

Khi tạo document đầu tiên trong mỗi collection, copy cấu trúc JSON bên dưới và điền dữ liệu thực tế.

---

## 1. Collection: `users`

### Document ID: 
Sử dụng **Firebase Auth UID** (lấy từ Authentication → Users)

### Fields:

```json
{
  "email": "admin@example.com",
  "name": "Admin User",
  "phone": "0123456789",
  "role": "admin",
  "avatarUrl": "",
  "isBlocked": false,
  "blockedReason": "",
  "socialProviders": [],
  "createdAt": [Timestamp - chọn "timestamp" và set thời gian hiện tại],
  "updatedAt": [Timestamp - chọn "timestamp" và set thời gian hiện tại]
}
```

**Lưu ý:**
- `role`: "admin" hoặc "customer"
- `createdAt` và `updatedAt`: Chọn type là **timestamp**
- `socialProviders`: Array of strings, ví dụ: ["google", "facebook"]

**Ví dụ cho Customer:**
```json
{
  "email": "customer@example.com",
  "name": "Nguyễn Văn A",
  "phone": "0987654321",
  "role": "customer",
  "avatarUrl": "",
  "isBlocked": false,
  "socialProviders": [],
  "createdAt": [timestamp],
  "updatedAt": [timestamp]
}
```

---

## 2. Collection: `products`

### Document ID: 
Sử dụng **Auto-ID** (để Firebase tự tạo)

### Fields:

```json
{
  "name": "Áo thun nam cổ tròn",
  "price": 250000,
  "type": "Áo thun",
  "category": "Men",
  "subCategory": "T-Shirts",
  "brand": "Nike",
  "material": "Cotton",
  "imageUrl": "https://example.com/image.jpg",
  "images": ["https://example.com/img1.jpg", "https://example.com/img2.jpg"],
  "description": "Áo thun nam chất lượng cao, thoáng mát, phù hợp mùa hè",
  "sizes": ["S", "M", "L", "XL"],
  "colors": ["Black", "White", "Blue"],
  "stock": 100,
  "rating": 0,
  "reviewCount": 0,
  "hasVariants": false,
  "tags": ["new", "sale", "summer"],
  "isActive": true,
  "createdAt": [Timestamp],
  "updatedAt": [Timestamp]
}
```

**Kiểu dữ liệu:**
- `price`, `stock`, `rating`: **number**
- `sizes`, `colors`, `images`, `tags`: **array** (chọn type là array, thêm từng phần tử)
- `description`: **string**
- `createdAt`, `updatedAt`: **timestamp**
- `isActive`, `hasVariants`: **boolean**

**Ví dụ khác:**
```json
{
  "name": "Quần jean nam",
  "price": 500000,
  "type": "Quần",
  "category": "Men",
  "subCategory": "Jeans",
  "brand": "Levi's",
  "material": "Denim",
  "imageUrl": "https://example.com/jean.jpg",
  "images": [],
  "description": "Quần jean nam form slim, chất liệu denim cao cấp",
  "sizes": ["28", "30", "32", "34", "36"],
  "colors": ["Blue", "Black"],
  "stock": 50,
  "rating": 4.5,
  "reviewCount": 12,
  "hasVariants": true,
  "tags": ["jean", "slim"],
  "isActive": true,
  "createdAt": [timestamp],
  "updatedAt": [timestamp]
}
```

---

## 3. Collection: `product_variants`

### Document ID: 
Sử dụng **Auto-ID**

### Fields:

```json
{
  "productId": "product_id_from_products_collection",
  "size": "M",
  "color": "Black",
  "sku": "PROD001-M-BLK",
  "stock": 25,
  "price": 250000,
  "imageUrl": "",
  "isActive": true,
  "reorderPoint": 10,
  "createdAt": [Timestamp],
  "updatedAt": [Timestamp]
}
```

**Lưu ý:**
- `productId`: Copy Document ID từ collection `products`
- `sku`: Mã SKU duy nhất, format: `PRODUCT-SIZE-COLOR`
- `reorderPoint`: Số lượng tối thiểu để cảnh báo hết hàng

**Ví dụ nhiều variants cho 1 sản phẩm:**

**Variant 1:**
```json
{
  "productId": "abc123",
  "size": "S",
  "color": "Black",
  "sku": "PROD001-S-BLK",
  "stock": 15,
  "price": 250000,
  "isActive": true,
  "reorderPoint": 10
}
```

**Variant 2:**
```json
{
  "productId": "abc123",
  "size": "M",
  "color": "Black",
  "sku": "PROD001-M-BLK",
  "stock": 25,
  "price": 250000,
  "isActive": true,
  "reorderPoint": 10
}
```

**Variant 3:**
```json
{
  "productId": "abc123",
  "size": "L",
  "color": "White",
  "sku": "PROD001-L-WHT",
  "stock": 20,
  "price": 250000,
  "isActive": true,
  "reorderPoint": 10
}
```

---

## 4. Collection: `cart`

### Document ID: 
Sử dụng **Auto-ID**

### Fields:

```json
{
  "userId": "user_id_from_auth",
  "productId": "product_id",
  "productName": "Áo thun nam cổ tròn",
  "productImageUrl": "https://example.com/image.jpg",
  "price": 250000,
  "quantity": 2,
  "selectedSize": "M",
  "selectedColor": "Black",
  "createdAt": [Timestamp]
}
```

**Lưu ý:**
- `userId`: Firebase Auth UID của người dùng
- `productId`: Document ID từ collection `products`
- `quantity`: Số lượng (number)

---

## 5. Collection: `orders`

### Document ID: 
Sử dụng **Auto-ID**

### Fields:

```json
{
  "userId": "user_id_from_auth",
  "items": [
    {
      "productId": "product_id",
      "productName": "Áo thun nam",
      "productImageUrl": "https://example.com/image.jpg",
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
    "district": "Quận Hoàn Kiếm",
    "ward": "Phường Tràng Tiền"
  },
  "deliveryType": "home_delivery",
  "pickupTime": null,
  "orderNotes": "Giao hàng vào buổi sáng",
  "status": "pending",
  "isProcessed": false,
  "paymentMethod": "cash",
  "paymentStatus": "pending",
  "trackingNumber": "",
  "canCancel": true,
  "canReturn": false,
  "createdAt": [Timestamp],
  "orderDate": "01/01/2024 10:30"
}
```

**Kiểu dữ liệu:**
- `items`: **array** (chọn type là array, thêm object vào)
- `shippingAddress`: **map** (chọn type là map, thêm các fields bên trong)
- `deliveryType`: "home_delivery" hoặc "store_pickup"
- `status`: "pending", "confirmed", "packed", "ready_to_ship", "shipped", "out_for_delivery", "delivered", "cancelled"
- `paymentMethod`: "cash", "card", "online", "cod"
- `paymentStatus`: "pending", "paid", "failed", "refunded"

---

## 6. Collection: `addresses`

### Document ID: 
Sử dụng **Auto-ID**

### Fields:

```json
{
  "userId": "user_id_from_auth",
  "fullName": "Nguyễn Văn A",
  "phone": "0123456789",
  "street": "123 Đường ABC",
  "city": "Hà Nội",
  "district": "Quận Hoàn Kiếm",
  "ward": "Phường Tràng Tiền",
  "isDefault": true,
  "createdAt": [Timestamp],
  "updatedAt": [Timestamp]
}
```

**Lưu ý:**
- `isDefault`: **boolean** - chỉ 1 address có thể là default

---

## 7. Collection: `coupons`

### Document ID: 
Sử dụng **Auto-ID**

### Fields:

```json
{
  "code": "SAVE20",
  "type": "percentage",
  "value": 20,
  "minimumOrderValue": 500000,
  "maximumDiscount": 100000,
  "validFrom": [Timestamp],
  "validUntil": [Timestamp],
  "usageLimit": 100,
  "usageCount": 0,
  "perUserLimit": 1,
  "isActive": true,
  "applicableCategories": [],
  "description": "Giảm 20% cho đơn hàng trên 500.000đ, tối đa 100.000đ",
  "createdAt": [Timestamp]
}
```

**Kiểu dữ liệu:**
- `type`: "percentage", "fixed", hoặc "free_shipping"
- `value`: 
  - Nếu `type` = "percentage": giá trị từ 0-100
  - Nếu `type` = "fixed": số tiền giảm (VD: 50000)
  - Nếu `type` = "free_shipping": để 0
- `applicableCategories`: **array** - để trống [] = áp dụng cho tất cả

**Ví dụ các loại coupon:**

**Coupon giảm phần trăm:**
```json
{
  "code": "SAVE20",
  "type": "percentage",
  "value": 20,
  "minimumOrderValue": 500000,
  "maximumDiscount": 100000
}
```

**Coupon giảm số tiền cố định:**
```json
{
  "code": "DISCOUNT50K",
  "type": "fixed",
  "value": 50000,
  "minimumOrderValue": 300000
}
```

**Coupon miễn phí ship:**
```json
{
  "code": "FREESHIP",
  "type": "free_shipping",
  "value": 0,
  "minimumOrderValue": 200000
}
```

---

## 8. Collection: `coupon_usage`

### Document ID: 
Sử dụng **Auto-ID**

### Fields:

```json
{
  "couponId": "coupon_document_id",
  "userId": "user_id_from_auth",
  "orderId": "order_document_id",
  "usedAt": [Timestamp]
}
```

**Lưu ý:**
- Tạo document này khi user sử dụng coupon trong đơn hàng

---

## 9. Collection: `reviews`

### Document ID: 
Sử dụng **Auto-ID**

### Fields:

```json
{
  "productId": "product_id",
  "userId": "user_id_from_auth",
  "userName": "Nguyễn Văn A",
  "orderId": "order_id",
  "rating": 5,
  "comment": "Sản phẩm rất tốt, chất lượng cao, giao hàng nhanh!",
  "adminReply": "",
  "adminReplyAt": null,
  "createdAt": [Timestamp],
  "isEligible": true,
  "isVerified": true
}
```

**Kiểu dữ liệu:**
- `rating`: **number** từ 1 đến 5
- `adminReply`: **string** - để trống nếu chưa có phản hồi
- `adminReplyAt`: **timestamp** hoặc **null**
- `isEligible`: **boolean** - true nếu review trong vòng 7 ngày sau khi nhận hàng
- `isVerified`: **boolean** - true nếu đã mua sản phẩm

---

## 10. Collection: `favorites`

### Document ID: 
Sử dụng **Auto-ID**

### Fields:

```json
{
  "userId": "user_id_from_auth",
  "productId": "product_id",
  "addedAt": [Timestamp]
}
```

**Lưu ý:**
- Tạo document này khi user thêm sản phẩm vào yêu thích

---

## 11. Collection: `order_cancellations`

### Document ID: 
Sử dụng **Auto-ID**

### Fields:

```json
{
  "orderId": "order_id",
  "userId": "user_id_from_auth",
  "reason": "Không cần nữa",
  "status": "pending",
  "requestedAt": [Timestamp],
  "processedAt": null,
  "processedBy": "",
  "adminNotes": ""
}
```

**Kiểu dữ liệu:**
- `status`: "pending", "approved", "rejected"
- `processedAt`: **timestamp** hoặc **null**
- `processedBy`: **string** - UID của admin xử lý

---

## 12. Collection: `returns`

### Document ID: 
Sử dụng **Auto-ID**

### Fields:

```json
{
  "orderId": "order_id",
  "userId": "user_id_from_auth",
  "items": [
    {
      "orderItemId": "item_id",
      "productId": "product_id",
      "productName": "Áo thun nam",
      "quantity": 1,
      "size": "M",
      "color": "Black"
    }
  ],
  "reason": "Sản phẩm không đúng size",
  "type": "return",
  "exchangeProductId": "",
  "status": "pending",
  "requestedAt": [Timestamp],
  "processedAt": null,
  "processedBy": "",
  "adminNotes": "",
  "refundAmount": 0,
  "trackingNumber": ""
}
```

**Kiểu dữ liệu:**
- `items`: **array** of objects
- `type`: "return" hoặc "exchange"
- `status`: "pending", "approved", "rejected", "processing", "completed"
- `exchangeProductId`: **string** - để trống nếu type = "return"

---

## 13. Collection: `notifications`

### Document ID: 
Sử dụng **Auto-ID**

### Fields:

```json
{
  "userId": "user_id_from_auth",
  "type": "order_update",
  "title": "Đơn hàng đã được xác nhận",
  "message": "Đơn hàng #12345 của bạn đã được xác nhận và đang được chuẩn bị",
  "data": {
    "orderId": "order_id"
  },
  "isRead": false,
  "createdAt": [Timestamp]
}
```

**Kiểu dữ liệu:**
- `userId`: **string** hoặc **null** (null = broadcast to all users)
- `type`: "order_update", "promotion", "new_product", "general"
- `data`: **map** - chứa thông tin bổ sung
- `isRead`: **boolean**

**Ví dụ notification broadcast:**
```json
{
  "userId": null,
  "type": "promotion",
  "title": "Khuyến mãi lớn",
  "message": "Giảm 50% cho tất cả sản phẩm",
  "data": {},
  "isRead": false,
  "createdAt": [timestamp]
}
```

---

## 14. Collection: `messages`

### Document ID: 
Sử dụng **Auto-ID**

### Fields:

```json
{
  "orderId": "order_id",
  "senderId": "user_id_from_auth",
  "senderRole": "customer",
  "senderName": "Nguyễn Văn A",
  "receiverId": "admin_user_id",
  "receiverRole": "admin",
  "message": "Khi nào đơn hàng được giao?",
  "isRead": false,
  "readAt": null,
  "createdAt": [Timestamp]
}
```

**Kiểu dữ liệu:**
- `senderRole`, `receiverRole`: "admin" hoặc "customer"
- `readAt`: **timestamp** hoặc **null**

---

## 📝 Hướng Dẫn Tạo Trong Firebase Console

### Cách tạo Field với các kiểu dữ liệu:

1. **String**: Chọn type "string", nhập text
2. **Number**: Chọn type "number", nhập số
3. **Boolean**: Chọn type "boolean", chọn true/false
4. **Timestamp**: Chọn type "timestamp", chọn ngày giờ
5. **Array**: 
   - Click "Add field"
   - Chọn type "array"
   - Click vào array để thêm elements
   - Với array of objects: thêm field type "map" vào array
6. **Map** (Object):
   - Click "Add field"
   - Chọn type "map"
   - Click vào map để thêm các fields bên trong

### Ví dụ tạo Array of Strings:
1. Add field → Type: **array**
2. Click vào array → Add item → Type: **string** → Value: "S"
3. Add item → Type: **string** → Value: "M"
4. Tiếp tục...

### Ví dụ tạo Map (Object):
1. Add field → Type: **map**
2. Click vào map → Add field → Name: "fullName", Type: **string**
3. Add field → Name: "phone", Type: **string**
4. Tiếp tục...

---

## ✅ Checklist Tạo Collections

- [ ] `users` - Tạo ít nhất 1 admin user
- [ ] `products` - Tạo ít nhất 2-3 sản phẩm mẫu
- [ ] `product_variants` - Tạo variants cho sản phẩm có hasVariants = true
- [ ] `cart` - Sẽ tự tạo khi user thêm vào giỏ
- [ ] `orders` - Sẽ tự tạo khi user đặt hàng
- [ ] `addresses` - Sẽ tự tạo khi user thêm địa chỉ
- [ ] `coupons` - Tạo ít nhất 1 coupon mẫu để test
- [ ] `coupon_usage` - Sẽ tự tạo khi dùng coupon
- [ ] `reviews` - Sẽ tự tạo khi user đánh giá
- [ ] `favorites` - Sẽ tự tạo khi user thích sản phẩm
- [ ] `order_cancellations` - Sẽ tự tạo khi user hủy đơn
- [ ] `returns` - Sẽ tự tạo khi user yêu cầu đổi/trả
- [ ] `notifications` - Có thể tạo thủ công hoặc từ app
- [ ] `messages` - Sẽ tự tạo khi user/admin nhắn tin

---

## 🎯 Collections Bắt Buộc Phải Tạo Ngay

1. **`users`** - Ít nhất 1 admin user
2. **`products`** - Ít nhất 2-3 sản phẩm để test
3. **`coupons`** - 1-2 coupon mẫu (tùy chọn)

Các collections khác sẽ được tạo tự động khi app chạy!

