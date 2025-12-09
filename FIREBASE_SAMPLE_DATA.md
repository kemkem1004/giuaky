# 📦 Dữ Liệu Mẫu - Copy & Paste Vào Firebase

## 🚀 Quick Start - Dữ Liệu Mẫu Để Test

Copy các dữ liệu dưới đây và paste vào Firebase Console để test nhanh ứng dụng.

---

## 1. Collection: `users`

### Admin User (Bắt buộc)

**Document ID:** [UID từ Authentication - copy UID của user admin]

**Fields:**
```
email: admin@example.com
name: Admin
phone: 0123456789
role: admin
avatarUrl: (để trống)
isBlocked: false
socialProviders: [] (array rỗng)
createdAt: [Timestamp - chọn thời gian hiện tại]
updatedAt: [Timestamp - chọn thời gian hiện tại]
```

### Customer User (Mẫu)

**Document ID:** [UID từ Authentication]

**Fields:**
```
email: customer@example.com
name: Nguyễn Văn A
phone: 0987654321
role: customer
avatarUrl: (để trống)
isBlocked: false
socialProviders: [] (array rỗng)
createdAt: [Timestamp]
updatedAt: [Timestamp]
```

---

## 2. Collection: `products`

### Sản phẩm 1: Áo thun nam

**Document ID:** Auto-ID

**Fields:**
```
name: Áo thun nam cổ tròn
price: 250000
type: Áo thun
category: Men
subCategory: T-Shirts
brand: Nike
material: Cotton
imageUrl: https://images.unsplash.com/photo-1521572163474-6864f9cf17ab
images: [] (array rỗng hoặc thêm URLs)
description: Áo thun nam chất lượng cao, thoáng mát, phù hợp mùa hè. Chất liệu cotton 100%, co giãn tốt.
sizes: ["S", "M", "L", "XL"] (array)
colors: ["Black", "White", "Blue"] (array)
stock: 100
rating: 0
reviewCount: 0
hasVariants: false
tags: ["new", "sale", "summer"] (array)
isActive: true
createdAt: [Timestamp]
updatedAt: [Timestamp]
```

### Sản phẩm 2: Quần jean nam

**Document ID:** Auto-ID

**Fields:**
```
name: Quần jean nam form slim
price: 500000
type: Quần
category: Men
subCategory: Jeans
brand: Levi's
material: Denim
imageUrl: https://images.unsplash.com/photo-1542272604-787c3835535d
images: []
description: Quần jean nam form slim, chất liệu denim cao cấp, bền đẹp theo thời gian.
sizes: ["28", "30", "32", "34", "36"] (array)
colors: ["Blue", "Black"] (array)
stock: 50
rating: 4.5
reviewCount: 12
hasVariants: true
tags: ["jean", "slim", "classic"] (array)
isActive: true
createdAt: [Timestamp]
updatedAt: [Timestamp]
```

### Sản phẩm 3: Áo sơ mi nữ

**Document ID:** Auto-ID

**Fields:**
```
name: Áo sơ mi nữ cổ bẻ
price: 350000
type: Áo sơ mi
category: Women
subCategory: Shirts
brand: Zara
material: Cotton
imageUrl: https://images.unsplash.com/photo-1594633312681-425c7b97ccd1
images: []
description: Áo sơ mi nữ cổ bẻ thanh lịch, phù hợp công sở và dạo phố.
sizes: ["S", "M", "L"] (array)
colors: ["White", "Pink", "Blue"] (array)
stock: 75
rating: 4.2
reviewCount: 8
hasVariants: false
tags: ["office", "elegant"] (array)
isActive: true
createdAt: [Timestamp]
updatedAt: [Timestamp]
```

---

## 3. Collection: `product_variants`

### Variant cho Quần jean (productId = ID của quần jean ở trên)

**Variant 1:**
```
productId: [ID của quần jean]
size: 30
color: Blue
sku: JEAN001-30-BLU
stock: 15
price: 500000
imageUrl: (để trống)
isActive: true
reorderPoint: 10
createdAt: [Timestamp]
updatedAt: [Timestamp]
```

**Variant 2:**
```
productId: [ID của quần jean]
size: 32
color: Blue
sku: JEAN001-32-BLU
stock: 20
price: 500000
imageUrl: (để trống)
isActive: true
reorderPoint: 10
createdAt: [Timestamp]
updatedAt: [Timestamp]
```

**Variant 3:**
```
productId: [ID của quần jean]
size: 30
color: Black
sku: JEAN001-30-BLK
stock: 10
price: 500000
imageUrl: (để trống)
isActive: true
reorderPoint: 10
createdAt: [Timestamp]
updatedAt: [Timestamp]
```

---

## 4. Collection: `coupons`

### Coupon 1: Giảm 20%

**Document ID:** Auto-ID

**Fields:**
```
code: SAVE20
type: percentage
value: 20
minimumOrderValue: 500000
maximumDiscount: 100000
validFrom: [Timestamp - ngày hôm nay]
validUntil: [Timestamp - 30 ngày sau]
usageLimit: 100
usageCount: 0
perUserLimit: 1
isActive: true
applicableCategories: [] (array rỗng = áp dụng tất cả)
description: Giảm 20% cho đơn hàng trên 500.000đ, tối đa 100.000đ
createdAt: [Timestamp]
```

### Coupon 2: Giảm 50.000đ

**Document ID:** Auto-ID

**Fields:**
```
code: DISCOUNT50K
type: fixed
value: 50000
minimumOrderValue: 300000
maximumDiscount: 0
validFrom: [Timestamp]
validUntil: [Timestamp - 30 ngày sau]
usageLimit: 50
usageCount: 0
perUserLimit: 1
isActive: true
applicableCategories: []
description: Giảm 50.000đ cho đơn hàng trên 300.000đ
createdAt: [Timestamp]
```

### Coupon 3: Miễn phí ship

**Document ID:** Auto-ID

**Fields:**
```
code: FREESHIP
type: free_shipping
value: 0
minimumOrderValue: 200000
maximumDiscount: 0
validFrom: [Timestamp]
validUntil: [Timestamp - 30 ngày sau]
usageLimit: 200
usageCount: 0
perUserLimit: 2
isActive: true
applicableCategories: []
description: Miễn phí vận chuyển cho đơn hàng trên 200.000đ
createdAt: [Timestamp]
```

---

## 5. Collection: `addresses` (Mẫu)

**Document ID:** Auto-ID

**Fields:**
```
userId: [UID của customer user]
fullName: Nguyễn Văn A
phone: 0987654321
street: 123 Đường ABC
city: Hà Nội
district: Quận Hoàn Kiếm
ward: Phường Tràng Tiền
isDefault: true
createdAt: [Timestamp]
updatedAt: [Timestamp]
```

---

## 📋 Checklist Tạo Dữ Liệu Mẫu

### Bắt buộc:
- [ ] Tạo 1 admin user trong `users`
- [ ] Tạo ít nhất 2-3 sản phẩm trong `products`
- [ ] Tạo ít nhất 1 coupon trong `coupons`

### Tùy chọn (để test đầy đủ):
- [ ] Tạo variants cho sản phẩm có `hasVariants = true`
- [ ] Tạo 1 customer user trong `users`
- [ ] Tạo 1 address mẫu trong `addresses`

### Sẽ tự tạo khi app chạy:
- `cart` - Khi user thêm vào giỏ
- `orders` - Khi user đặt hàng
- `reviews` - Khi user đánh giá
- `favorites` - Khi user thích sản phẩm
- Các collections khác...

---

## 🎯 Hướng Dẫn Copy-Paste

### Trong Firebase Console:

1. **Vào Firestore Database → Data**
2. **Click "Start collection"** hoặc chọn collection có sẵn
3. **Document ID:**
   - Với `users`: Paste UID từ Authentication
   - Với các collection khác: Chọn **Auto-ID**
4. **Add field:**
   - Click "Add field"
   - Nhập **Field name** (ví dụ: `name`)
   - Chọn **Type** (string, number, boolean, timestamp, array, map)
   - Nhập **Value**
5. **Lặp lại** cho tất cả fields
6. **Click "Save"**

### Lưu ý khi tạo Array:

**Ví dụ tạo `sizes: ["S", "M", "L"]`:**

1. Add field → Name: `sizes`, Type: **array**
2. Click vào array `sizes`
3. Click "Add item" → Type: **string**, Value: `S`
4. Click "Add item" → Type: **string**, Value: `M`
5. Click "Add item" → Type: **string**, Value: `L`

### Lưu ý khi tạo Map (Object):

**Ví dụ tạo `shippingAddress` trong orders:**

1. Add field → Name: `shippingAddress`, Type: **map**
2. Click vào map `shippingAddress`
3. Add field → Name: `fullName`, Type: **string**, Value: `Nguyễn Văn A`
4. Add field → Name: `phone`, Type: **string**, Value: `0123456789`
5. Tiếp tục...

---

## ✅ Sau Khi Tạo Xong

1. Kiểm tra lại tất cả collections đã có dữ liệu
2. Test app để đảm bảo đọc được dữ liệu
3. Tạo thêm dữ liệu khi cần test các tính năng khác

---

## 🔗 Xem Thêm

- `FIREBASE_COLLECTIONS_FIELDS.md` - Chi tiết về từng field
- `FIREBASE_SETUP_GUIDE.md` - Hướng dẫn setup đầy đủ

