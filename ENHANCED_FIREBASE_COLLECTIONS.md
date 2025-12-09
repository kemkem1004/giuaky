# Enhanced Firebase Collections Structure

## 📊 New Collections Required

### 1. **product_variants** Collection
**Purpose**: SKU-level inventory management

```javascript
{
  variantId: string (document ID),
  productId: string,
  size: string,
  color: string,
  sku: string, // Stock Keeping Unit
  stock: number,
  price: number (optional, variant-specific),
  imageUrl: string (optional, variant-specific image),
  isActive: boolean,
  reorderPoint: number, // Low stock threshold
  createdAt: timestamp,
  updatedAt: timestamp
}
```

**Indexes**:
- `productId` - For product variants
- `sku` (unique) - For SKU lookup
- Composite: `productId` + `size` + `color` - For variant lookup
- `stock` - For low stock queries

---

### 2. **coupons** Collection
**Purpose**: Discount code management

```javascript
{
  couponId: string (document ID),
  code: string (unique), // e.g., "SAVE20"
  type: "percentage" | "fixed" | "free_shipping",
  value: number, // Percentage (0-100) or fixed amount
  minimumOrderValue: number,
  maximumDiscount: number, // For percentage coupons
  validFrom: timestamp,
  validUntil: timestamp,
  usageLimit: number, // 0 = unlimited
  usageCount: number,
  perUserLimit: number,
  isActive: boolean,
  applicableCategories: array<string>, // Empty = all categories
  description: string,
  createdAt: timestamp
}
```

**Indexes**:
- `code` (unique) - For coupon lookup
- `isActive` - For active coupons
- `validUntil` - For expired coupons

---

### 3. **coupon_usage** Collection
**Purpose**: Track coupon usage per user

```javascript
{
  usageId: string (document ID),
  couponId: string,
  userId: string,
  orderId: string,
  usedAt: timestamp
}
```

**Indexes**:
- Composite: `couponId` + `userId` - For per-user limit check
- `userId` - For user's coupon history

---

### 4. **order_cancellations** Collection
**Purpose**: Track order cancellation requests

```javascript
{
  cancellationId: string (document ID),
  orderId: string,
  userId: string,
  reason: string,
  status: "pending" | "approved" | "rejected",
  requestedAt: timestamp,
  processedAt: timestamp,
  processedBy: string, // Admin userId
  adminNotes: string
}
```

**Indexes**:
- `orderId` - For order cancellation lookup
- `userId` - For user's cancellations
- `status` - For pending cancellations

---

### 5. **returns** Collection
**Purpose**: Track return/exchange requests

```javascript
{
  returnId: string (document ID),
  orderId: string,
  userId: string,
  items: array<{
    orderItemId: string,
    productId: string,
    productName: string,
    quantity: number,
    size: string,
    color: string
  }>,
  reason: string,
  type: "return" | "exchange",
  exchangeProductId: string, // If exchange
  status: "pending" | "approved" | "rejected" | "processing" | "completed",
  requestedAt: timestamp,
  processedAt: timestamp,
  processedBy: string, // Admin userId
  adminNotes: string,
  refundAmount: number,
  trackingNumber: string
}
```

**Indexes**:
- `orderId` - For order returns
- `userId` - For user's returns
- `status` - For pending returns

---

### 6. **notifications** Collection
**Purpose**: Push notification management

```javascript
{
  notificationId: string (document ID),
  userId: string, // null for broadcast
  type: "order_update" | "promotion" | "new_product" | "general",
  title: string,
  message: string,
  data: object, // Additional data (orderId, productId, etc.)
  isRead: boolean,
  createdAt: timestamp,
  scheduledFor: timestamp (optional)
}
```

**Indexes**:
- `userId` - For user notifications
- `isRead` - For unread notifications
- `createdAt` (descending) - For recent notifications

---

### 7. **analytics** Collection
**Purpose**: Business metrics and reporting

```javascript
{
  analyticsId: string (document ID),
  date: string, // YYYY-MM-DD
  metrics: {
    totalOrders: number,
    totalRevenue: number,
    totalCustomers: number,
    newCustomers: number,
    abandonedCarts: number,
    averageOrderValue: number,
    bestSellingProducts: array<{productId: string, quantity: number}>,
    bestSellingCategories: array<{category: string, revenue: number}>
  },
  updatedAt: timestamp
}
```

**Indexes**:
- `date` - For date-based queries

---

### 8. **customer_service** Collection
**Purpose**: Support tickets and customer inquiries

```javascript
{
  ticketId: string (document ID),
  orderId: string (optional),
  userId: string,
  subject: string,
  message: string,
  type: "order_inquiry" | "product_question" | "return_request" | "other",
  status: "open" | "in_progress" | "resolved" | "closed",
  priority: "low" | "medium" | "high",
  assignedTo: string, // Admin userId
  createdAt: timestamp,
  updatedAt: timestamp,
  messages: array<{
    senderId: string,
    senderRole: "admin" | "customer",
    message: string,
    createdAt: timestamp
  }>
}
```

**Indexes**:
- `userId` - For user's tickets
- `orderId` - For order-related tickets
- `status` - For open tickets
- `assignedTo` - For admin's assigned tickets

---

## 🔄 Enhanced Existing Collections

### **products** Collection (Enhanced)
Add fields:
- `subCategory: string`
- `brand: string`
- `material: string`
- `images: array<string>` (multiple images)
- `hasVariants: boolean`
- `tags: array<string>`
- `createdAt: timestamp`
- `updatedAt: timestamp`

### **orders** Collection (Enhanced)
Add fields:
- `subtotal: number`
- `shippingCost: number`
- `tax: number`
- `discount: number`
- `couponCode: string`
- `deliveryType: "home_delivery" | "store_pickup"`
- `pickupTime: timestamp`
- `orderNotes: string`
- `status: "pending" | "confirmed" | "packed" | "ready_to_ship" | "shipped" | "out_for_delivery" | "delivered" | "cancelled"`
- `paymentStatus: "pending" | "paid" | "failed" | "refunded"`
- `trackingNumber: string`
- `confirmedAt: timestamp`
- `packedAt: timestamp`
- `shippedAt: timestamp`
- `deliveredAt: timestamp`
- `canCancel: boolean`
- `canReturn: boolean`

### **users** Collection (Enhanced)
Add fields:
- `socialProviders: array<string>` // ["google", "facebook", "apple"]
- `lastLoginAt: timestamp`
- `preferences: object` // User preferences

---

## 🔍 Query Examples

### Get Product Variants:
```kotlin
db.collection("product_variants")
  .whereEqualTo("productId", productId)
  .whereEqualTo("isActive", true)
  .get()
```

### Check Low Stock:
```kotlin
db.collection("product_variants")
  .whereLessThanOrEqualTo("stock", "reorderPoint")
  .whereEqualTo("isActive", true)
  .get()
```

### Validate Coupon:
```kotlin
val now = Timestamp.now()
db.collection("coupons")
  .whereEqualTo("code", couponCode)
  .whereEqualTo("isActive", true)
  .whereLessThanOrEqualTo("validFrom", now)
  .whereGreaterThanOrEqualTo("validUntil", now)
  .get()
```

### Get User's Unread Notifications:
```kotlin
db.collection("notifications")
  .whereEqualTo("userId", userId)
  .whereEqualTo("isRead", false)
  .orderBy("createdAt", Query.Direction.DESCENDING)
  .get()
```

---

## ✅ Implementation Checklist

- [ ] Create all new collections in Firestore
- [ ] Set up indexes for all queries
- [ ] Update existing collections with new fields
- [ ] Configure security rules for new collections
- [ ] Set up Cloud Functions for:
  - Low stock alerts
  - Notification sending
  - Analytics calculation
  - Coupon validation

