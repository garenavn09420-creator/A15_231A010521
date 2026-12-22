# KẾ HOẠCH DEMO — BẢO VỆ ĐỒ ÁN INT4211 (12 phút)

**Nhóm:** Cá nhân / Nhóm 01 — Lê Hoàng Thiện Nhân (`231A010521`)  
**Đề số:** INT4211-DA01  
**Tên hệ thống:** Hệ thống Quản lý Thực đơn & Sinh viên (Android Java + SQLite / Backend API)

## 1. Chuẩn bị trước khi vào phòng (9 việc bắt buộc)

| # | Việc cần làm | Vì sao bắt buộc | Xong? |
|---|---|---|---|
| 1 | Đánh thức backend **5 phút trước giờ** (gọi thử endpoint health/list) | Render free ngủ sau 15 phút; lần gọi đầu mất ~1 phút | [x] |
| 2 | Kiểm tra Supabase / CSDL chưa bị tạm dừng | Project free ngủ sau 7 ngày không hoạt động | [x] |
| 3 | Nạp đủ **≥ 20 bản ghi** dữ liệu mẫu có tiếng Việt đủ dấu | Dữ liệu 3 dòng không chứng minh được cuộn, tìm kiếm, phân trang | [ ] (hạn 24/12) |
| 4 | Chuẩn bị sẵn thiết bị chạy bản Admin & Client (hoặc 2 máy tách biệt) | Demo đi một mạch từ Admin sang Client mượt mà | [x] |
| 5 | Cài sẵn bản **RELEASE** (`app-release.apk`), không chạy trực tiếp từ Android Studio | Bản release đã ký mới là sản phẩm nộp thật | [ ] (từ Lab A14) |
| 6 | Đăng nhập sẵn hoặc lưu tài khoản demo dễ gõ | Tránh gõ sai mật khẩu dài làm mất 2 phút quý giá | [x] |
| 7 | Bật sẵn mạng dự phòng 4G từ điện thoại (đã thử trước) | Wi-Fi phòng học đông người thường chập chờn | [x] |
| 8 | Chuẩn bị sẵn bộ **ảnh chụp dự phòng** cho từng bước demo | Nếu mất mạng vẫn chuyển sang ảnh trình bày kịp tiến độ | [x] |
| 9 | Bật chế độ **Không làm phiền (Do Not Disturb)** trên máy chiếu & điện thoại | Tránh tin nhắn riêng tư bật lên giữa buổi bảo vệ | [x] |

## 2. Dàn bài 12 phút (Demo chiếm 7/12 phút)

| Phút | Nội dung trình bày | Màn hình chiếu |
|---|---|---|
| **0–1** | Bài toán & đối tượng người dùng của hệ thống quản lý trên di động Android | Slide 1–2 |
| **1–2** | Kiến trúc tổng thể (1 sơ đồ duy nhất): Tầng Giao diện (`Activity` / `RecyclerView`) → Tầng DAO (`SinhVienDao`) → Tầng Lưu trữ (`SQLiteOpenHelper` v2 / Backend API + Supabase) | Slide kiến trúc |
| **2–6** | **Demo App Quản trị (Admin Android — bản Release):** Thêm bản ghi có dấu + email → sửa giữ nguyên mã → **tắt hẳn app mở lại** chứng minh dữ liệu còn → tìm kiếm bằng `SearchView` (thử dấu `'`) → sắp xếp theo điểm & xoay ngang → xóa + **Hoàn tác** → xuất **CSV UTF-8 BOM** | Máy 1 (Android) |
| **6–9** | **Demo App Client / Xác minh CSDL thật:** Mở ứng dụng Client (hoặc Database Inspector / bảng Supabase) cho thấy bản ghi vừa tạo từ Admin đã xuất hiện tức thì → thực hiện xem chi tiết, lọc & nghiệp vụ chính | Máy 2 / Database Inspector |
| **9–10** | **Điểm nhấn kỹ thuật riêng:** `DbHelper.onUpgrade()` nâng `DB_VERSION 1 → 2` bằng `ALTER TABLE` không mất dữ liệu cũ, giao dịch `xoaNhieu()` (`beginTransaction/setTransactionSuccessful/endTransaction`) và `CsvExporter` gắn BOM `\uFEFF` | Mã nguồn (`DbHelper.java`, `SinhVienDao.java`) |
| **10–11** | **Phân công & đóng góp Git:** Chạy `git shortlog -sn --all` và `git log --oneline --graph --all` (hoặc GitHub *Insights → Contributors*) chứng minh nhánh tính năng & số commit ≥ 15 | Terminal / GitHub |
| **11–12** | **Hạn chế còn lại & hướng phát triển:** Chưa tích hợp đồng bộ nền WorkManager khi mất mạng dài; hướng phát triển mở rộng Room + đồng bộ 2 chiều | Slide cuối |

## 3. Năm quy tắc khi demo

1. **Đi một mạch từ Admin sang Client / CSDL:** Tạo bản ghi mới ở Admin rồi mở ngay Client / bảng CSDL cho thấy bản ghi đó xuất hiện thực.
2. **Không demo tính năng chưa chắc chắn:** Ưu tiên các luồng chạy ổn định 100%, không crash.
3. **Luôn có ảnh chụp dự phòng cho từng bước:** Chuyển sang ảnh dự phòng ngay nếu mạng gặp sự cố, không sửa mã tại chỗ.
4. **Không đọc mã nguồn trên máy chiếu:** Chỉ mở đúng tệp mã khi hội đồng yêu cầu kiểm tra.
5. **Giữ đúng mốc thời gian 12 phút:** Dành trọn 7 phút cho phần phần mềm chạy thật.

## 4. Câu hỏi hội đồng hay hỏi — Bằng chứng mở trực tiếp

| # | Câu hỏi hội đồng | Chỗ phải MỞ RA cho hội đồng xem |
|---|---|---|
| 1 | **Mật khẩu lưu thế nào?** | Mở bảng `users` trong Supabase / CSDL chỉ rõ cột `password_hash` lưu chuỗi băm **bcrypt** (`$2b$10$...`), mở hàm `bcrypt.hash()` ở backend. |
| 2 | **Người dùng gõ dấu nháy đơn `'` vào ô tìm kiếm thì sao?** | Gõ trực tiếp `'` tại ô `SearchView` trên app (không crash, trả về rỗng); mở `SinhVienDao.danhSach()` chỉ rõ `LIKE ?` với `selectionArgs`. |
| 3 | **Ai được gọi API xóa?** | Mở middleware phân quyền (`authMiddleware` / `requireRole('admin')`) ở **backend** chứng minh kiểm tra JWT & vai trò tại server. |
| 4 | **Dữ liệu tiếng Việt hiển thị thế nào?** | Demo bản ghi tiếng Việt đủ dấu (`Nguyễn Văn A`, `Lê Hoàng Thiện Nhân`, `Phở bò tái`) và mở tệp `danh_sach_sinh_vien.csv` có UTF-8 BOM (`\uFEFF`). |
| 5 | **Người nào làm phần nào?** | Chạy `git shortlog -sn --all` và mở tab **GitHub → Insights → Contributors** cùng đồ thị nhánh `git log --oneline --graph --all`. |
| 6 | **Nhiều người sửa chung một tệp thì xử lý ra sao?** | Mở commit gỡ xung đột thật `f7a0500` tại `src/MenuService.java` (gộp tham số `anh` và `danhMuc` của hai nhánh + kiểm thử `MenuTest`). |
| 7 | **App mất mạng thì sao?** | Bật **Chế độ máy bay (Airplane Mode)** cho xem thông báo lỗi thân thiện + nút **Thử lại** (hoặc app SQLite vẫn đọc/ghi cục bộ bình thường). |

## 5. Chấm thử trước buổi bảo vệ

- Chạy kiểm thử toàn bộ luồng demo ít nhất 2 lần theo thang điểm đồ án (CRUD, nâng cấp CSDL, kiểm tra 3 lớp, bảo mật tham số SQL, bản Release ký đúng chuẩn, số commit Git).
- Khắc phục dứt điểm bất kỳ hạng mục nào dưới 70% trước ngày bảo vệ.
