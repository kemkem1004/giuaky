# ⚡ Quick Fix - Khắc Phục Lỗi Nhanh

## Bước 1: Clean & Rebuild
```
1. Build → Clean Project
2. Build → Rebuild Project
3. File → Invalidate Caches → Invalidate and Restart
```

## Bước 2: Kiểm tra Emulator
```
1. Tắt emulator hoàn toàn
2. Cold Boot emulator (khởi động lại từ đầu)
3. Hoặc tạo emulator mới với:
   - RAM: 2048MB+
   - API Level: 33+
```

## Bước 3: Test trên Device Thật
```
1. Kết nối Android phone qua USB
2. Enable USB Debugging
3. Run app trên device thật
```

## Bước 4: Kiểm tra Firebase
```
1. Đảm bảo google-services.json đã có trong app/
2. Đảm bảo Firebase project đã enable Firestore
3. Kiểm tra Security Rules đã publish chưa
```

## Bước 5: Kiểm tra Code
```
1. Đảm bảo không có null pointer exceptions
2. Kiểm tra Firebase initialization
3. Kiểm tra permissions trong AndroidManifest.xml
```

## Nếu App Vẫn Chạy Được:
- Lỗi này có thể bỏ qua
- Chỉ là warning từ system apps
- Tiếp tục phát triển app bình thường

## Nếu App Bị Crash:
1. Xem Logcat với filter: `com.example.thigiuaki`
2. Tìm dòng có `FATAL EXCEPTION`
3. Copy lỗi cụ thể và hỏi lại

