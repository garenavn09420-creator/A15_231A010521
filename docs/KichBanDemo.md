# KỊCH BẢN DEMO — BẢO VỆ ĐỒ ÁN INT4211 (12 phút)

**Nhóm:** Cá nhân / Nhóm 01 — Lê Hoàng Thiện Nhân (`231A010521`)  
**Đề số:** INT4211-DA01  
**Tên hệ thống:** Hệ thống Quản lý Thực đơn & Sinh viên (Android Java + SQLite / Backend API)

> In hoặc mở sẵn kịch bản này trước giờ bảo vệ và **tập chạy ít nhất hai lần** có bấm đồng hồ.

## 1. Chuẩn bị trước khi vào phòng (9 việc bắt buộc)

| # | Việc cần làm | Vì sao bắt buộc | Ai lo | Xong? |
|---|---|---|---|---|
| 1 | Đánh thức backend **5 phút trước giờ** (gọi thử endpoint health/list) | Render free ngủ sau 15 phút; lần gọi đầu mất ~1 phút | Lê Hoàng Thiện Nhân | [x] |
| 2 | Kiểm tra Supabase / CSDL chưa bị tạm dừng | Project free ngủ sau 7 ngày không hoạt động | Lê Hoàng Thiện Nhân | [x] |
| 3 | Nạp đủ **≥ 20 bản ghi** dữ liệu mẫu có tiếng Việt đủ dấu | Dữ liệu 3 dòng không chứng minh được cuộn, tìm kiếm, phân trang | Lê Hoàng Thiện Nhân | [ ] (hạn 24/12) |
| 4 | Chuẩn bị sẵn thiết bị chạy bản Admin & Client (hoặc 2 máy tách biệt) | Demo đi một mạch từ Admin sang Client mượt mà | Lê Hoàng Thiện Nhân | [x] |
| 5 | Cài sẵn bản **RELEASE** (`app-release.apk`), không chạy trực tiếp từ Android Studio | Bản release đã ký mới là sản phẩm nộp thật | Lê Hoàng Thiện Nhân | [ ] (từ Lab A14) |
| 6 | Đăng nhập sẵn hoặc lưu tài khoản demo dễ gõ | Tránh gõ sai mật khẩu dài làm mất 2 phút quý giá | Lê Hoàng Thiện Nhân | [x] |
| 7 | Bật sẵn mạng dự phòng 4G từ điện thoại (đã thử trước) | Wi-Fi phòng học đông người thường chập chờn | Lê Hoàng Thiện Nhân | [x] |
| 8 | Chuẩn bị sẵn bộ **ảnh chụp dự phòng** cho từng bước demo | Nếu mất mạng vẫn chuyển sang ảnh trình bày chuyên nghiệp | Lê Hoàng Thiện Nhân | [x] |
| 9 | Bật chế độ **Không làm phiền (Do Not Disturb)** trên máy chiếu & điện thoại | Tránh tin nhắn riêng tư bật lên giữa buổi bảo vệ | Lê Hoàng Thiện Nhân | [x] |

## 2. Dàn bài 12 phút (Demo chiếm 7/12 phút)

| Phút | Nội dung trình bày | Người nói | Màn hình chiếu |
|---|---|---|---|
| **0–1** | **Bài toán & người dùng** (đúng 1 câu súc tích): *"Hệ thống giúp cửa hàng/nhà trường quản lý danh mục, thêm/sửa/xóa, tìm kiếm và xuất báo cáo CSV trực tiếp trên di động Android, đồng bộ dữ liệu bền vững."* | Lê Hoàng Thiện Nhân | Slide 1–2 |
| **1–2** | **Kiến trúc tổng thể** (1 sơ đồ duy nhất): Tầng Giao diện (`Activity` / `RecyclerView`) → Tầng DAO (`SinhVienDao`) → Tầng Lưu trữ (`SQLiteOpenHelper` v2 / API Backend + Supabase). | Lê Hoàng Thiện Nhân | Slide kiến trúc |
| **2–6** | **Demo App Quản trị (Admin Android — bản Release):** Mở app → thêm 1 bản ghi tiếng Việt có dấu + email → sửa giữ nguyên mã → **tắt hẳn app mở lại** chứng minh dữ liệu còn → tìm kiếm bằng `SearchView` (thử gõ dấu `'`) → sắp xếp theo điểm & xoay ngang → xóa + bấm **Hoàn tác** → xuất tệp **CSV UTF-8 BOM**. | Lê Hoàng Thiện Nhân | Máy 1 (Android) |
| **6–9** | **Demo App Client / Xác minh CSDL thật:** Mở ứng dụng Client (hoặc Database Inspector / bảng Supabase) cho hội đồng thấy đúng bản ghi vừa tạo từ Admin đã xuất hiện tức thì → thực hiện thao tác xem chi tiết, lọc & nghiệp vụ chính. | Lê Hoàng Thiện Nhân | Máy 2 / Database Inspector |
| **9–10** | **Điểm nhấn kỹ thuật riêng:** Trình chiếu nhanh `DbHelper.onUpgrade()` nâng `DB_VERSION 1 → 2` bằng `ALTER TABLE` không mất dữ liệu cũ, giao dịch `xoaNhieu()` (`beginTransaction/setTransactionSuccessful/endTransaction`) và `CsvExporter` gắn BOM `\uFEFF`. | Lê Hoàng Thiện Nhân | Mã nguồn (`DbHelper.java`, `SinhVienDao.java`) |
| **10–11** | **Phân công & đóng góp Git:** Mở terminal chạy trực tiếp `git shortlog -sn --all` và `git log --oneline --graph --all` (hoặc tab GitHub *Insights → Contributors*) chứng minh nhánh tính năng & số commit ≥ 15. | Lê Hoàng Thiện Nhân | Terminal / GitHub |
| **11–12** | **Hạn chế còn lại & hướng phát triển (nói thật):** Chưa tích hợp đồng bộ nền WorkManager khi mất mạng dài và chưa mở rộng phân quyền đa vai trò nâng cao; hướng phát triển tích hợp Room + đồng bộ 2 chiều. | Lê Hoàng Thiện Nhân | Slide cuối |

## 3. Năm quy tắc vàng khi demo

1. **Đi một mạch từ Admin sang Client / CSDL:** Tạo bản ghi mới ở Admin rồi mở ngay Client / bảng CSDL cho hội đồng thấy bản ghi đó — bằng chứng thuyết phục nhất rằng hệ thống hoạt động thực.
2. **Không demo tính năng chưa chắc chắn:** Thà demo 5 tính năng chạy mượt 100% còn hơn 10 tính năng mà có 2 cái crash.
3. **Luôn có ảnh chụp dự phòng cho từng bước:** Nếu mạng hoặc máy gặp sự cố, nói thẳng *"đây là ảnh chụp dự phòng do mạng đang chậm"* rồi trình bày tiếp, tuyệt đối không đứng im sửa mã trước hội đồng.
4. **Không đọc mã nguồn trên máy chiếu:** Chỉ mở đúng tệp mã khi hội đồng hỏi và phải nhớ trước đường dẫn tệp.
5. **Giữ đúng mốc thời gian 12 phút:** Dành trọn 7 phút cho phần phần mềm chạy thật, tránh sa đà lý thuyết slide.

## 4. Câu hỏi hội đồng hay hỏi — Mở gì ra cho hội đồng xem?

| # | Câu hỏi hội đồng | Chỗ phải MỞ RA cho hội đồng xem (không chỉ trả lời miệng) |
|---|---|---|
| 1 | **Mật khẩu lưu thế nào?** | Mở bảng `users` trong Supabase / CSDL: chỉ rõ cột `password_hash` lưu chuỗi băm **bcrypt** (`$2b$10$...`), tuyệt đối không lưu mật khẩu dạng chữ thường; mở hàm `bcrypt.hash()` ở backend. |
| 2 | **Người dùng gõ dấu nháy đơn `'` vào ô tìm kiếm thì sao?** | **Gõ trực tiếp `'` ngay tại ô `SearchView`** trên app cho thấy không crash và trả về rỗng; sau đó mở `SinhVienDao.danhSach()` chỉ rõ `LIKE ?` với `selectionArgs` (`"%" + tuKhoa + "%"`), không nối chuỗi SQL. |
| 3 | **Ai được gọi API xóa?** | Mở tệp middleware phân quyền (`authMiddleware` / `requireRole('admin')`) ở **backend** chứng minh kiểm tra JWT & vai trò tại server, không chỉ ẩn nút Xóa trên giao diện app Client. |
| 4 | **Dữ liệu tiếng Việt hiển thị thế nào?** | Demo ngay bản ghi tiếng Việt đủ dấu (`Nguyễn Văn A`, `Lê Hoàng Thiện Nhân`, `Phở bò tái`), đồng thời mở tệp `danh_sach_sinh_vien.csv` chỉ rõ 3 byte UTF-8 BOM (`\uFEFF`) giúp Excel không lỗi phông chữ. |
| 5 | **Người nào làm phần nào?** | Chạy ngay lệnh `git shortlog -sn --all` và mở tab **GitHub → Insights → Contributors** cùng đồ thị nhánh `git log --oneline --graph --all`. |
| 6 | **Nhiều người sửa chung một tệp thì xử lý ra sao?** | Mở commit gỡ xung đột thật `f7a0500` trên GitHub: kể lại vụ xung đột tại `src/MenuService.java` giữa nhánh `feat/quan-ly-mon-an` (thêm tham số `anh`) và `feat/loc-va-tim-kiem` (thêm tham số `danhMuc`), giải thích cách gộp cả hai thay đổi rồi chạy `MenuTest` trước khi commit. |
| 7 | **App mất mạng thì sao?** | Bật **Chế độ máy bay (Airplane Mode)** ngay lúc demo để hội đồng thấy thông báo lỗi thân thiện + nút **Thử lại** (hoặc app SQLite vẫn đọc/ghi nội bộ bình thường không crash). |

## 5. Chấm thử trước buổi bảo vệ

- Chạy diễn tập đủ 12 phút trước buổi bảo vệ ít nhất 2 lần, tự chấm chéo từng tiêu chí trong thang điểm đồ án (CRUD, nâng cấp CSDL, kiểm tra 3 lớp, bảo mật tham số SQL, bản Release ký đúng chuẩn, số commit Git).
- Bất kỳ hạng mục nào dưới 70% phải khắc phục dứt điểm trước ngày bảo vệ.
