# E-Commerce Application - Complete Requirements

## Overview
A comprehensive e-commerce application for selling products with two user roles: **Admin** and **Customer**. Built with Android (Jetpack Compose) and Firebase backend.

---

## 🔐 Authentication & User Management

### Features:
- **User Registration**: Create account with email, password, phone number
- **User Login**: Login with email and password
- **Role-based Access**: Two roles - Admin and Customer
- **Profile Management**: 
  - Change password
  - Update email address
  - Update phone number

---

## 👤 Customer Features

### 1. Product Browsing
- View all available products
- **Search Functionality**:
  - Search by product name
  - Filter by category/type
  - Filter by price range
- **Product Sections**:
  - **New Products**: Display products added recently (based on Firebase timestamp)
  - **Best Sellers**: Display products based on order frequency from order history

### 2. Product Details
- View complete product information
- Product images gallery
- Product description
- Price and availability
- Size/Color options (if applicable)
- **Add to Cart**:
  - Select quantity
  - Select size/color variants
  - Two checkout options:
    - **Pay Now**: Immediate checkout for selected product
    - **Continue Shopping**: Add to cart and continue browsing

### 3. Shopping Cart
- View all cart items
- Modify quantities
- Remove items
- **Checkout Options**:
  - Checkout all cart items
  - Individual item checkout

### 4. Checkout Process
- **Delivery Options**:
  - **Home Delivery**: Enter delivery address
  - **Store Pickup**: Select pickup time slot
- **Order Notes**: Add special instructions/notes for the order
- Payment processing
- Order confirmation

### 5. Order Management
- **Order History**: View all past orders
- **Order Status Tracking**: 
  - Pending
  - Processing
  - Shipped
  - Delivered
  - Cancelled
- View order details (items, total, delivery info, notes)

### 6. Product Reviews & Ratings
- **Review Period**: Customers can write reviews within 7 days after order delivery
- Write product reviews with ratings (1-5 stars)
- Reviews displayed under product details
- View all reviews for a product

---

## 👨‍💼 Admin Features

### 1. All Customer Features
- Admins have access to all customer functionalities

### 2. Product Management
- **Add Products**: Create new products with all details
- **Edit Products**: Update product information
- **Delete Products**: Remove products from catalog
- Manage product images, prices, stock, categories

### 3. Order Management
- View all customer orders
- **Process Orders**: 
  - Mark orders as "Processed" or "Unprocessed"
  - Update order status (Pending → Processing → Shipped → Delivered)
- View order details and customer information

### 4. Statistics & Analytics
- **Order Statistics**: View order counts, trends
- **Revenue Reports**:
  - Daily revenue
  - Monthly revenue
  - Revenue trends and charts

### 5. Customer Management
- View customer information
- View customer order history
- **Block Users**: 
  - Block customers who don't receive orders with invalid reasons
  - Prevent blocked users from making new orders

### 6. Review Management
- View all customer reviews
- **Reply to Reviews**: Admin can respond to customer reviews
- Moderate reviews if needed

### 7. Messaging System
- **Order-related Messaging**: 
  - Admin can message customers about their orders
  - Customers can message admin about their orders
  - Real-time chat functionality
  - Message history per order

---

## 📊 Firebase Collections Structure

### Required Firebase Collections:

#### 1. **users**
```javascript
{
  userId: string (document ID),
  email: string,
  name: string,
  phone: string,
  role: "admin" | "customer",
  avatarUrl: string (optional),
  isBlocked: boolean,
  blockedReason: string (optional),
  createdAt: timestamp,
  updatedAt: timestamp
}
```

#### 2. **products**
```javascript
{
  productId: string (document ID),
  name: string,
  description: string,
  price: number,
  category: string,
  type: string,
  images: array<string>,
  sizes: array<string>,
  colors: array<string>,
  stock: number,
  rating: number (average),
  reviewCount: number,
  createdAt: timestamp, // For "New Products" section
  updatedAt: timestamp
}
```

#### 3. **cart**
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
  createdAt: timestamp
}
```

#### 4. **orders**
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
  orderNotes: string,
  status: "pending" | "processing" | "shipped" | "delivered" | "cancelled",
  isProcessed: boolean,
  paymentMethod: string,
  createdAt: timestamp,
  deliveredAt: timestamp (for review eligibility check),
  orderDate: string
}
```

#### 5. **reviews**
```javascript
{
  reviewId: string (document ID),
  productId: string,
  userId: string,
  userName: string,
  orderId: string, // Link to order
  rating: number (1-5),
  comment: string,
  adminReply: string (optional),
  adminReplyAt: timestamp (optional),
  createdAt: timestamp,
  isEligible: boolean // Within 7 days of delivery
}
```

#### 6. **messages**
```javascript
{
  messageId: string (document ID),
  orderId: string, // Link to order
  senderId: string, // userId
  senderRole: "admin" | "customer",
  receiverId: string, // userId
  receiverRole: "admin" | "customer",
  message: string,
  isRead: boolean,
  createdAt: timestamp
}
```

#### 7. **addresses**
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
  createdAt: timestamp
}
```

#### 8. **favorites** (Wishlist)
```javascript
{
  favoriteId: string (document ID),
  userId: string,
  productId: string,
  addedAt: timestamp
}
```

#### 9. **statistics** (Optional - for caching)
```javascript
{
  statId: string (document ID),
  date: string, // YYYY-MM-DD format
  dailyRevenue: number,
  orderCount: number,
  month: string, // YYYY-MM format
  monthlyRevenue: number
}
```

#### 10. **blocked_users** (Optional - separate collection)
```javascript
{
  blockId: string (document ID),
  userId: string,
  blockedBy: string, // admin userId
  reason: string,
  blockedAt: timestamp,
  orderId: string (related order if applicable)
}
```

---

## 🔥 Firebase Security Rules Requirements

### Firestore Rules:
```javascript
rules_version = '2';
service cloud.firestore {
  match /databases/{database}/documents {
    
    // Users collection
    match /users/{userId} {
      allow read: if request.auth != null;
      allow write: if request.auth != null && request.auth.uid == userId;
      allow update: if request.auth != null && 
        (request.auth.uid == userId || 
         get(/databases/$(database)/documents/users/$(request.auth.uid)).data.role == 'admin');
    }
    
    // Products collection
    match /products/{productId} {
      allow read: if request.auth != null;
      allow create, update, delete: if request.auth != null && 
        get(/databases/$(database)/documents/users/$(request.auth.uid)).data.role == 'admin';
    }
    
    // Cart collection
    match /cart/{cartId} {
      allow read, write: if request.auth != null && 
        resource.data.userId == request.auth.uid;
    }
    
    // Orders collection
    match /orders/{orderId} {
      allow read: if request.auth != null && 
        (resource.data.userId == request.auth.uid || 
         get(/databases/$(database)/documents/users/$(request.auth.uid)).data.role == 'admin');
      allow create: if request.auth != null && 
        request.resource.data.userId == request.auth.uid;
      allow update: if request.auth != null && 
        get(/databases/$(database)/documents/users/$(request.auth.uid)).data.role == 'admin';
    }
    
    // Reviews collection
    match /reviews/{reviewId} {
      allow read: if request.auth != null;
      allow create: if request.auth != null && 
        request.resource.data.userId == request.auth.uid;
      allow update: if request.auth != null && 
        (resource.data.userId == request.auth.uid || 
         get(/databases/$(database)/documents/users/$(request.auth.uid)).data.role == 'admin');
    }
    
    // Messages collection
    match /messages/{messageId} {
      allow read: if request.auth != null && 
        (resource.data.senderId == request.auth.uid || 
         resource.data.receiverId == request.auth.uid);
      allow create: if request.auth != null && 
        (request.resource.data.senderId == request.auth.uid);
    }
    
    // Addresses collection
    match /addresses/{addressId} {
      allow read, write: if request.auth != null && 
        resource.data.userId == request.auth.uid;
    }
    
    // Favorites collection
    match /favorites/{favoriteId} {
      allow read, write: if request.auth != null && 
        resource.data.userId == request.auth.uid;
    }
  }
}
```

---

## 📱 Additional Features to Implement

### For Customer:
1. ✅ Product browsing with search/filter
2. ✅ Product details with add to cart
3. ✅ Shopping cart management
4. ✅ Checkout with delivery options
5. ✅ Order history and tracking
6. ✅ Product reviews (within 7 days)
7. ✅ Profile management (password, email, phone)
8. ⏳ New Products section
9. ⏳ Best Sellers section
10. ⏳ Order notes
11. ⏳ Messaging with admin

### For Admin:
1. ✅ Product CRUD operations
2. ✅ Order management
3. ⏳ Order statistics
4. ⏳ Revenue reports (daily/monthly)
5. ⏳ Customer management
6. ⏳ Block users functionality
7. ⏳ Reply to reviews
8. ⏳ Messaging with customers
9. ⏳ Order processing status

---

## 🎯 Implementation Priority

### Phase 1 (Core Features - Already Implemented):
- Authentication & Registration
- Product browsing & details
- Shopping cart
- Basic checkout
- Order history

### Phase 2 (Enhanced Features - To Implement):
- New Products section
- Best Sellers section
- Order notes
- Delivery time selection
- Product reviews system
- Profile update (password, email, phone)

### Phase 3 (Admin Features - To Implement):
- Order statistics dashboard
- Revenue reports
- Customer management
- Block users
- Reply to reviews

### Phase 4 (Communication - To Implement):
- Messaging system between admin and customers
- Real-time chat for order-related discussions

---

## 📝 Notes

- All timestamps should use Firebase Timestamp
- Review eligibility: Check if `deliveredAt` is within 7 days
- Best sellers: Calculate from order items frequency
- New products: Sort by `createdAt` timestamp descending
- Order status updates should be logged for audit trail
- Blocked users should not be able to create new orders

