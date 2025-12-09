# 🚀 Hướng Dẫn Chạy App - E-Commerce

## ✅ Đã Sửa Tất Cả Lỗi

Tất cả lỗi compile đã được sửa:
- ✅ Icon Receipt → Description
- ✅ Icon ambiguity → Đã chỉ rõ parameter
- ✅ BuildConfig import → Đã sửa
- ✅ Thiếu @OptIn → Đã thêm
- ✅ Internet permissions → Đã thêm
- ✅ Type inference → Đã sửa
- ✅ Missing imports → Đã thêm

---

## 📋 Checklist Trước Khi Chạy

### 1. Firebase Setup (Bắt buộc)
- [ ] Firebase project đã tạo
- [ ] Authentication (Email/Password) đã bật
- [ ] Firestore Database đã tạo
- [ ] File `google-services.json` đã download và đặt trong `app/`
- [ ] Security Rules đã cấu hình (xem `FIREBASE_SETUP_GUIDE.md`)

### 2. Firestore Collections (Tối thiểu)
- [ ] Collection `users` - Tạo ít nhất 1 admin user
- [ ] Collection `products` - Tạo ít nhất 2-3 sản phẩm mẫu

**Xem chi tiết:** `FIREBASE_SAMPLE_DATA.md`

### 3. Android Studio
- [ ] Gradle sync thành công
- [ ] Không có lỗi compile
- [ ] Emulator/Device đã sẵn sàng

---

## 🎯 Các Bước Chạy App

### Bước 1: Sync Gradle
```
File → Sync Project with Gradle Files
```

### Bước 2: Clean Project
```
Build → Clean Project
```

### Bước 3: Rebuild Project
```
Build → Rebuild Project
```

### Bước 4: Run App
```
Click Run button (▶️) hoặc Shift + F10
```

---

## 🧪 Test App

### Test Flow Cơ Bản:

1. **Màn hình Role Selection**
   - Chọn "Khách hàng" hoặc "Quản trị viên"

2. **Đăng nhập/Đăng ký**
   - Nếu chưa có tài khoản: Click "Đăng ký"
   - Nếu đã có: Đăng nhập với email/password

3. **Xem sản phẩm** (Customer)
   - Vào tab "Sản phẩm"
   - Xem danh sách sản phẩm từ Firestore
   - Click vào sản phẩm để xem chi tiết

4. **Thêm vào giỏ hàng**
   - Chọn size và color
   - Click "Thêm vào giỏ"
   - Vào tab "Giỏ hàng" để xem

5. **Thanh toán**
   - Từ giỏ hàng, click "Thanh toán"
   - Nhập địa chỉ giao hàng
   - Chọn phương thức thanh toán
   - Click "Đặt hàng"

6. **Xem đơn hàng**
   - Vào tab "Đơn hàng"
   - Xem lịch sử đơn hàng

---

## ⚠️ Nếu Gặp Lỗi

### Lỗi Firebase Connection:
```
- Kiểm tra internet
- Kiểm tra google-services.json
- Kiểm tra Firebase project đã enable Firestore chưa
```

### Lỗi Permission Denied:
```
- Kiểm tra Security Rules trong Firestore
- Đảm bảo user đã đăng nhập
- Kiểm tra role của user (admin/customer)
```

### App Crash:
```
1. Mở Logcat
2. Filter: com.example.thigiuaki
3. Tìm dòng có "FATAL EXCEPTION"
4. Copy lỗi và kiểm tra
```

### Không thấy dữ liệu:
```
- Kiểm tra Collections trong Firestore đã có data chưa
- Kiểm tra field names có đúng không
- Kiểm tra isActive = true cho products
```

---

## 📚 Tài Liệu Tham Khảo

- `FIREBASE_SETUP_GUIDE.md` - Hướng dẫn setup Firebase
- `FIREBASE_SAMPLE_DATA.md` - Dữ liệu mẫu để test
- `FIREBASE_COLLECTIONS_FIELDS.md` - Chi tiết fields
- `FIXES_APPLIED.md` - Các lỗi đã sửa
- `TROUBLESHOOTING.md` - Khắc phục sự cố

---

## ✅ App Sẵn Sàng Chạy!

Nếu đã làm đủ các bước trên, app sẽ chạy được. Chúc bạn thành công! 🎉

