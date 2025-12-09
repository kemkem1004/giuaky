# 🔧 Troubleshooting Guide - Lỗi Hệ Thống Android

## Lỗi: DeadObjectException / Binder Transaction Failure

### Nguyên nhân:
- Lỗi hệ thống Android, không phải lỗi code của bạn
- Process bị kill đột ngột
- Emulator/device có vấn đề
- Out of memory

### Giải pháp:

#### 1. Khởi động lại Emulator/Device
```
- Tắt emulator hoàn toàn
- Mở lại emulator
- Hoặc restart device thật
```

#### 2. Clean và Rebuild Project
```
Build → Clean Project
Build → Rebuild Project
```

#### 3. Tăng RAM cho Emulator
```
- Vào AVD Manager
- Edit emulator
- Advanced Settings → RAM: 2048MB hoặc cao hơn
```

#### 4. Kiểm tra Logcat Filter
```
- Mở Logcat
- Filter theo package name: com.example.thigiuaki
- Bỏ qua các log từ system apps
```

#### 5. Test trên Device Thật
```
- Kết nối Android device qua USB
- Enable USB Debugging
- Run trên device thật thay vì emulator
```

#### 6. Kiểm tra Memory Usage
```
- Settings → Developer Options → Memory
- Kiểm tra xem có app nào đang chiếm quá nhiều RAM không
```

---

## Các Lỗi Thường Gặp Khác

### Lỗi Firebase Connection
```
- Kiểm tra internet connection
- Kiểm tra google-services.json đã đúng chưa
- Kiểm tra Firebase project đã enable Firestore chưa
```

### Lỗi Permission Denied
```
- Kiểm tra Security Rules trong Firestore
- Đảm bảo user đã đăng nhập
- Kiểm tra role của user
```

### App Crash khi Start
```
- Kiểm tra MainActivity có đúng không
- Kiểm tra Firebase initialization
- Xem Logcat để tìm lỗi cụ thể
```

---

## Debug Checklist

- [ ] App có build thành công không?
- [ ] App có install được không?
- [ ] App có crash khi mở không?
- [ ] Firebase có kết nối được không?
- [ ] User có đăng nhập được không?
- [ ] Có đọc được data từ Firestore không?

---

## Nếu Vẫn Lỗi

1. **Xem Logcat đầy đủ:**
   - Mở Logcat
   - Filter: `com.example.thigiuaki`
   - Tìm lỗi có tag `AndroidRuntime` hoặc `FATAL`

2. **Kiểm tra code:**
   - Đảm bảo không có null pointer
   - Kiểm tra Firebase initialization
   - Kiểm tra permissions trong AndroidManifest.xml

3. **Test từng phần:**
   - Test authentication trước
   - Test đọc data từ Firestore
   - Test UI components

