# BIÊN BẢN SPRINT REVIEW — ĐỒ ÁN INT4211

**Nhóm:** Cá nhân / Nhóm 01 (Lê Hoàng Thiện Nhân – MSSV `231A010521`)  
**Mã đề:** INT4211-DA01  
**Tên hệ thống:** Hệ thống Quản lý Thực đơn & Sinh viên (Android Java + SQLite / REST API)

**Sprint số:** 03 (Tuần 15 – Tổng rà soát & Chuẩn bị bảo vệ)  
**Từ ngày:** 15/12/2026 **Đến ngày:** 22/12/2026

**Thời gian họp:** 19h00 ngày 22/12/2026 **Hình thức:** Online (Google Meet)

**Có mặt:** Lê Hoàng Thiện Nhân (`231A010521` – Nhóm trưởng / Thư ký / Android & Git Lead)  
**Vắng:** Không (0 thành viên vắng)

---

## 1. Cam kết đầu sprint và kết quả

| # | Việc đã cam kết | Người làm | Trạng thái | Bằng chứng (commit / nhánh / kiểm thử) |
|---|---|---|---|---|
| 1 | Khởi tạo `.gitignore` chuẩn Android (chặn `build/`, `*.jks`, `keystore.properties`, `local.properties`) | Lê Hoàng Thiện Nhân | Xong | Commit `b60456e` trên `main`, kiểm chứng bằng `git check-ignore -v` |
| 2 | Dựng luồng CRUD món ăn hỗ trợ tham số ảnh, cập nhật giá & xóa trên nhánh riêng | Lê Hoàng Thiện Nhân | Xong | Nhánh `feat/quan-ly-mon-an` (`0d84613`, `ea9e6d3`, `3680382`) đã merge vào `main` (`1a95c4e`) |
| 3 | Dựng tìm kiếm theo tên, lọc theo giá và thực hành gỡ xung đột Git thật với `main` | Lê Hoàng Thiện Nhân | Xong | Nhánh `feat/loc-va-tim-kiem` (`00beec9`, `f6dbb6b`, gỡ xung đột `f7a0500`, `07a59ae`) đã merge vào `main` (`f42c788`) |
| 4 | Hoàn thiện bộ app thực hành Android A4–A13 (SQLite CRUD, `ALTER TABLE` nâng bản `v1 → v2`, xuất CSV UTF-8 BOM) | Lê Hoàng Thiện Nhân | Xong | Đã build APK, đạt 100% JUnit test, kiểm thử trên máy ảo và push đầy đủ lên GitHub |
| 5 | Hoàn tất ký bản Release APK (Lab A14) và diễn tập bảo vệ 12 phút (2 lượt bấm giờ) | Lê Hoàng Thiện Nhân | Dở | Đang hoàn thiện đóng gói bản Release ký keystore `doan-int4211.jks` (không commit khóa lên GitHub) |

> Quy ước: "Xong" chỉ được ghi khi mã đã **merge vào nhánh `main`** và biên dịch/chạy kiểm thử thành công.

## 2. Demo đã trình bày

| Thứ tự | Tính năng | Chạy trên | Ai bấm | Kết quả |
|---|---|---|---|---|
| 1 | Quy trình nhánh Git & gỡ xung đột gộp cả 2 nhánh (`MenuService.java`) | Windows JDK 25 / Git CLI | Lê Hoàng Thiện Nhân | Đạt (`MenuTest`: `ALL MENU TESTS PASSED!`) |
| 2 | App Android Quản lý SV SQLite CRUD + nâng cấp `v1 → v2` + Xuất CSV | Android Emulator API 37 | Lê Hoàng Thiện Nhân | Đạt (đủ 10/10 tình huống kiểm thử) |
| 3 | Kiểm chứng `.gitignore` chặn `*.jks`, `keystore.properties`, `build/` | Git CLI (`git check-ignore`) | Lê Hoàng Thiện Nhân | Đạt (100% bị chặn không lọt vào repo) |

**Backend / CSDL đang chạy:** SQLite nội bộ (`quanlysv.db` v2) & cấu hình triển khai Render/Supabase cho đồ án nhóm (`https://int4211-api-231a010521.onrender.com` — dự kiến đánh thức trước giờ bảo vệ 5 phút).  
**Lần chạy kiểm thử thành công gần nhất lúc:** 23h20 ngày 22/12/2026.

## 3. Số liệu sprint

| Chỉ số | Giá trị |
|---|---|
| Tổng số commit trong repo `A15_231A010521` | **16 commit** (≥ 15 commit theo yêu cầu tối thiểu) |
| Số commit của từng người (`git shortlog -sn --all`) | Lê Hoàng Thiện Nhân (`231A010521`): **16 commit** |
| Số nhánh tính năng / tài liệu đã merge vào `main` | **3 nhánh** (`feat/quan-ly-mon-an`, `feat/loc-va-tim-kiem`, `docs/sprint-review-va-kich-ban`) |
| Số xung đột thật đã tạo & gỡ sạch | **1 xung đột** tại `src/MenuService.java` (commit `f7a0500`) |
| Số màn hình Android đã xong / tổng số dự kiến | **8 / 8 màn hình** (chuỗi Lab A4–A13) |
| Số bộ Unit Test JUnit 4 đạt | **100% đạt** (không lỗi biên dịch, không crash) |

## 4. Việc chưa xong và lý do

| Việc | Lý do thật (không viết "không đủ thời gian") | Hướng xử lý | Hạn mới |
|---|---|---|---|
| Diễn tập thuyết trình 12 phút có bấm giờ 2 lượt | Chưa cài xong bản APK Release cuối cùng từ Lab A14 lên máy demo chính thức | Hoàn tất ký APK Release, cài cố định lên máy kiểm thử rồi bấm đồng hồ tập chạy 2 lượt trọn vẹn | 24/12/2026 |
| Nạp đủ ≥ 20 bản ghi tiếng Việt có dấu trên bản đồ án cuối | Hiện bộ dữ liệu kiểm thử mới có 9–10 bản ghi mẫu | Tạo script nạp 25 bản ghi có dấu đầy đủ (tên, lớp, email, giá tiền) và chụp sẵn bộ ảnh dự phòng | 24/12/2026 |

## 5. Vướng mắc cần giảng viên hỗ trợ

1. Xác nhận danh sách tiêu chí bắt buộc cho buổi bảo vệ khi bảo vệ cá nhân/nhóm nhỏ (có cần bật Branch Protection trên repo Private với 1 tài khoản collaborator là giảng viên hay không).
2. Xác nhận định dạng nộp bản APK Release (nộp trực tiếp lên LMS hay gắn vào GitHub Releases của repo).

## 6. Cam kết cho sprint tới (chuẩn bị bảo vệ)

| # | Việc | Người làm | Hạn | Tiêu chí coi là xong |
|---|---|---|---|---|
| 1 | Hoàn tất ký và kiểm thử bản APK Release (`app-release.apk`) | Lê Hoàng Thiện Nhân | 23/12/2026 | Cài đặt `app-release.apk` lên máy, chạy trơn tru cả 4 thao tác CRUD, không crash, không lọt `*.jks` lên GitHub |
| 2 | Bật Branch Protection rule cho nhánh `main` trên GitHub | Lê Hoàng Thiện Nhân | 23/12/2026 | Nhánh `main` yêu cầu Pull Request trước khi merge, đã mời giảng viên làm Collaborator |
| 3 | Nạp đủ ≥ 20 bản ghi tiếng Việt có dấu & chụp bộ ảnh dự phòng | Lê Hoàng Thiện Nhân | 24/12/2026 | Mở bảng dữ liệu thấy đủ ≥ 20 dòng tiếng Việt có dấu; lưu sẵn thư mục ảnh chụp dự phòng cho mọi bước demo |
| 4 | Tập chạy trọn vẹn kịch bản bảo vệ 12 phút ít nhất 2 lần | Lê Hoàng Thiện Nhân | 25/12/2026 | Chạy mượt toàn bộ luồng demo trong đúng 11–12 phút, không quá giờ, sẵn sàng trả lời đủ 7 câu hỏi hội đồng |

## 7. Rút kinh nghiệm (mỗi người một câu)

| Thành viên | Việc nên tiếp tục làm | Việc nên dừng lại |
|---|---|---|
| Lê Hoàng Thiện Nhân (`231A010521`) | Tiếp tục tách nhánh theo tính năng, kiểm tra `git diff` trước khi commit, viết commit theo tiền tố chuẩn (`feat:`, `fix:`, `docs:`, `test:`) và chạy kiểm thử ngay sau khi gỡ xung đột. | Dừng thói quen push thẳng vào nhánh `main` và dừng để sót file cấu hình máy cá nhân trước khi kiểm tra `.gitignore`. |

---

**Thư ký:** Lê Hoàng Thiện Nhân (`231A010521`) &nbsp;&nbsp;&nbsp;&nbsp; **Nhóm trưởng:** Lê Hoàng Thiện Nhân (`231A010521`)

*Nộp kèm báo cáo Lab A15 & đồ án cuối kỳ. Đặt trong thư mục `docs/` của repository.*
