# Firebase Collections Structure - Complete Reference

## 📋 Summary of Required Collections

This document lists all Firebase Firestore collections needed for the complete e-commerce application.

---

## 1. **users** Collection

**Purpose**: Store user account information

**Document Structure**:
```javascript
{
  userId: string (document ID = Firebase Auth UID),
  email: string,
  name: string,
  phone: string,
  role: "admin" | "customer",
  avatarUrl: string (optional),
  isBlocked: boolean,
  blockedReason: string (optional),
  blockedAt: timestamp (optional),
  blockedBy: string (optional, admin userId),
  createdAt: timestamp,
  updatedAt: timestamp
}
```

**Indexes Needed**:
- `role` (for admin queries)
- `isBlocked` (for filtering blocked users)

---

## 2. **products** Collection

**Purpose**: Store product catalog information

**Document Structure**:
```javascript
{
  productId: string (document ID),
  name: string,
  description: string,
  price: number,
  category: string, // e.g., "Men", "Women", "Kids", "Accessories"
  type: string, // e.g., "Shirt", "Pants", "Shoes"
  images: array<string>, // Array of image URLs
  sizes: array<string>, // e.g., ["S", "M", "L", "XL"]
  colors: array<string>, // e.g., ["Black", "White", "Blue"]
  stock: number,
  rating: number, // Average rating (0-5)
  reviewCount: number, // Total number of reviews
  createdAt: timestamp, // For "New Products" section
  updatedAt: timestamp,
  isActive: boolean // For soft delete
}
```

**Indexes Needed**:
- `createdAt` (descending) - For new products
- `category` - For filtering
- `price` - For price sorting
- `rating` (descending) - For best rated products

---

## 3. **cart** Collection

**Purpose**: Store shopping cart items

**Document Structure**:
```javascript
{
  cartId: string (document ID),
  userId: string,
  productId: string,
  productName: string,
  productImageUrl: string,
  price: number,
  quantity: number,
  selectedSize: string,
  selectedColor: string,
  createdAt: timestamp,
  updatedAt: timestamp
}
```

**Indexes Needed**:
- `userId` - For user's cart queries

---

## 4. **orders** Collection

**Purpose**: Store customer orders

**Document Structure**:
```javascript
{
  orderId: string (document ID),
  userId: string,
  items: array<{
    productId: string,
    productName: string,
    productImageUrl: string,
    price: number,
    quantity: number,
    selectedSize: string,
    selectedColor: string
  }>,
  totalAmount: number,
  shippingAddress: {
    fullName: string,
    phone: string,
    street: string,
    city: string,
    district: string,
    ward: string
  },
  deliveryType: "home_delivery" | "store_pickup",
  pickupTime: timestamp (optional, for store pickup),
  orderNotes: string, // Customer notes/instructions
  status: "pending" | "processing" | "shipped" | "delivered" | "cancelled",
  isProcessed: boolean, // Admin processing flag
  paymentMethod: "cash" | "card" | "online",
  createdAt: timestamp,
  processedAt: timestamp (optional),
  shippedAt: timestamp (optional),
  deliveredAt: timestamp, // For review eligibility (7 days)
  cancelledAt: timestamp (optional),
  orderDate: string, // Formatted date string
  cancellationReason: string (optional)
}
```

**Indexes Needed**:
- `userId` - For customer order history
- `createdAt` (descending) - For recent orders
- `status` - For filtering by status
- `isProcessed` - For admin order management
- `deliveredAt` - For review eligibility queries

---

## 5. **reviews** Collection

**Purpose**: Store product reviews and ratings

**Document Structure**:
```javascript
{
  reviewId: string (document ID),
  productId: string,
  userId: string,
  userName: string,
  orderId: string, // Link to order for verification
  rating: number, // 1-5 stars
  comment: string,
  images: array<string> (optional), // Review images
  adminReply: string (optional),
  adminReplyAt: timestamp (optional),
  adminRepliedBy: string (optional), // Admin userId
  createdAt: timestamp,
  isEligible: boolean, // Within 7 days of delivery
  isVerified: boolean, // Verified purchase
  helpfulCount: number // For future feature
}
```

**Indexes Needed**:
- `productId` - For product reviews
- `userId` - For user's reviews
- `createdAt` (descending) - For recent reviews
- `rating` - For rating filtering

---

## 6. **messages** Collection

**Purpose**: Store messages between admin and customers about orders

**Document Structure**:
```javascript
{
  messageId: string (document ID),
  orderId: string, // Link to order
  senderId: string, // userId
  senderRole: "admin" | "customer",
  senderName: string,
  receiverId: string, // userId
  receiverRole: "admin" | "customer",
  message: string,
  isRead: boolean,
  readAt: timestamp (optional),
  createdAt: timestamp,
  attachments: array<string> (optional) // Image URLs
}
```

**Indexes Needed**:
- `orderId` - For order-related messages
- `senderId` - For sent messages
- `receiverId` - For received messages
- `createdAt` (ascending) - For chronological order
- Composite: `orderId` + `createdAt` - For order message thread

---

## 7. **addresses** Collection

**Purpose**: Store customer shipping addresses

**Document Structure**:
```javascript
{
  addressId: string (document ID),
  userId: string,
  fullName: string,
  phone: string,
  street: string,
  city: string,
  district: string,
  ward: string,
  isDefault: boolean,
  createdAt: timestamp,
  updatedAt: timestamp
}
```

**Indexes Needed**:
- `userId` - For user's addresses

---

## 8. **favorites** Collection

**Purpose**: Store user's favorite/wishlist items

**Document Structure**:
```javascript
{
  favoriteId: string (document ID),
  userId: string,
  productId: string,
  addedAt: timestamp
}
```

**Indexes Needed**:
- `userId` - For user's favorites
- Composite: `userId` + `productId` - For duplicate check

---

## 9. **statistics** Collection (Optional - for caching)

**Purpose**: Cache daily/monthly statistics for performance

**Document Structure**:
```javascript
{
  statId: string (document ID),
  date: string, // YYYY-MM-DD format
  dailyRevenue: number,
  orderCount: number,
  month: string, // YYYY-MM format
  monthlyRevenue: number,
  monthlyOrderCount: number,
  updatedAt: timestamp
}
```

**Indexes Needed**:
- `date` - For daily stats
- `month` - For monthly stats

---

## 10. **blocked_users** Collection (Optional - separate tracking)

**Purpose**: Track user blocking history

**Document Structure**:
```javascript
{
  blockId: string (document ID),
  userId: string,
  blockedBy: string, // admin userId
  reason: string,
  orderId: string (optional, related order),
  blockedAt: timestamp,
  isActive: boolean
}
```

**Indexes Needed**:
- `userId` - For user blocking queries
- `isActive` - For active blocks

---

## 11. **order_items_stats** Collection (Optional - for best sellers)

**Purpose**: Track product sales for "Best Sellers" calculation

**Document Structure**:
```javascript
{
  statId: string (document ID),
  productId: string,
  productName: string,
  totalSold: number, // Total quantity sold
  totalOrders: number, // Number of orders containing this product
  lastSoldAt: timestamp,
  updatedAt: timestamp
}
```

**Indexes Needed**:
- `totalSold` (descending) - For best sellers ranking
- `totalOrders` (descending) - Alternative ranking

---

## 📊 Collection Relationships

```
users (1) ──→ (many) orders
users (1) ──→ (many) cart
users (1) ──→ (many) addresses
users (1) ──→ (many) favorites
users (1) ──→ (many) reviews
users (1) ──→ (many) messages

products (1) ──→ (many) cart
products (1) ──→ (many) reviews
products (1) ──→ (many) order_items_stats

orders (1) ──→ (many) messages
orders (1) ──→ (many) reviews
```

---

## 🔍 Query Examples

### Get New Products (last 10):
```javascript
db.collection("products")
  .orderBy("createdAt", "desc")
  .limit(10)
  .get()
```

### Get Best Sellers:
```javascript
db.collection("order_items_stats")
  .orderBy("totalSold", "desc")
  .limit(10)
  .get()
```

### Get Eligible Reviews (within 7 days):
```javascript
const sevenDaysAgo = Timestamp.fromDate(
  new Date(Date.now() - 7 * 24 * 60 * 60 * 1000)
);

db.collection("reviews")
  .where("isEligible", "==", true)
  .where("createdAt", ">=", sevenDaysAgo)
  .get()
```

### Get Daily Revenue:
```javascript
const today = new Date().toISOString().split('T')[0]; // YYYY-MM-DD

db.collection("orders")
  .where("orderDate", "==", today)
  .where("status", "!=", "cancelled")
  .get()
  // Sum totalAmount
```

### Get Order Messages:
```javascript
db.collection("messages")
  .where("orderId", "==", orderId)
  .orderBy("createdAt", "asc")
  .get()
```

---

## ✅ Implementation Checklist

- [ ] Create all collections in Firestore
- [ ] Set up Firestore indexes for all queries
- [ ] Configure Firestore security rules
- [ ] Set up Firebase Authentication (Email/Password)
- [ ] Create sample data for testing
- [ ] Set up Cloud Functions (if needed for statistics)
- [ ] Configure Firebase Storage for product images
- [ ] Set up real-time listeners for messages

---

## 📝 Notes

1. **Timestamps**: Always use Firebase `Timestamp` type, not JavaScript Date
2. **Indexes**: Create composite indexes for complex queries (e.g., userId + createdAt)
3. **Security**: Implement proper security rules for each collection
4. **Performance**: Use pagination for large collections (orders, reviews)
5. **Caching**: Consider caching statistics to reduce read operations
6. **Backup**: Regular backups of critical collections (orders, users)

