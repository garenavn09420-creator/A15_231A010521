# BẢNG PHÂN CÔNG, SỐ COMMIT & NHẬT KÝ GỠ XUNG ĐỘT GIT — LAB A15

- **Sinh viên thực hiện:** Lê Hoàng Thiện Nhân (`231A010521`)
- **Repository:** `https://github.com/garenavn09420-creator/A15_231A010521`
- **Cấu hình Git trên Windows:** `core.autocrlf = input`, `pull.rebase = false`, nhánh chính `main`

## 1. Bảng phân công nhiệm vụ & đóng góp commit

| Thành viên | MSSV | Vai trò | Nhánh phụ trách | Số commit (`git shortlog -sn --all`) | Sản phẩm đã merge vào `main` |
|---|---|---|---|---:|---|
| Lê Hoàng Thiện Nhân | `231A010521` | Nhóm trưởng · Thư ký · Android & Git Lead | `main`, `feat/quan-ly-mon-an`, `feat/loc-va-tim-kiem`, `docs/sprint-review-va-kich-ban` | **17** | `.gitignore` chuẩn Android, `MenuService` + `MenuTest` (đã gỡ xung đột thật), `BienBanSprint.md`, `KichBanDemo.md`, `PhanCongVaDongGop.md` |

> *Ghi chú:* Trong phạm vi bài thực hành cá nhân `A15_231A010521`, sinh viên thực hành trọn vẹn toàn bộ chu trình làm việc nhóm trên 3 nhánh tách biệt và tạo đủ ≥ 15 commit sạch theo quy ước Conventional Commits (`chore:`, `feat:`, `fix:`, `test:`, `docs:`, `merge:`).

## 2. Danh sách 3 nhánh đã merge vào `main`

| # | Tên nhánh | Mục tiêu | Commit merge vào `main` | Kiểm thử sau merge |
|---|---|---|---|---|
| 1 | `feat/quan-ly-mon-an` | Bổ sung tham số ảnh món ăn, cập nhật giá và xóa món trong `MenuService` | `1a95c4e` | Biên dịch `javac` & chạy `AppRunner` thành công |
| 2 | `feat/loc-va-tim-kiem` | Bổ sung danh mục, tìm kiếm theo tên, lọc theo giá và **gỡ xung đột thật** với `main` (`f7a0500`) | `f42c788` | Biên dịch `javac` & chạy `MenuTest`: `ALL MENU TESTS PASSED!` |
| 3 | `docs/sprint-review-va-kich-ban` | Hoàn thiện Biên bản Sprint Review, Kịch bản bảo vệ 12 phút và Bảng phân công | *(merge commit mới nhất trên `main`)* | Rà soát đầy đủ 4 sản phẩm Lab A15 |

## 3. Tóm tắt ca gỡ xung đột thật (`src/MenuService.java`)

1. Nhánh `feat/quan-ly-mon-an` sửa hàm `themMonAn(String ten, int gia)` → `themMonAn(String ten, int gia, String anh)` và merge vào `main` trước (`1a95c4e`).
2. Nhánh `feat/loc-va-tim-kiem` (tách từ commit nền `8dceb71` trước khi merge #1) sửa **đúng cùng dòng đó** thành `themMonAn(String ten, int gia, String danhMuc)`.
3. Khi chạy `git merge main` trên `feat/loc-va-tim-kiem`, Git báo xung đột thật:
   `CONFLICT (content): Merge conflict in src/MenuService.java`.
4. **Cách gỡ đúng:** Xóa cả 3 dòng đánh dấu `<<<<<<< HEAD`, `=======`, `>>>>>>> main`, **gộp cả hai thay đổi** thành `themMonAn(String ten, int gia, String anh, String danhMuc)` và giữ trọn vẹn các hàm của cả 2 nhánh (`capNhatGia`, `xoaMonAn`, `timKiemTheoTen`, `locTheoGiaToiDa`).
5. Biên dịch lại bằng `javac`, chạy kiểm thử `AppRunner` + `MenuTest` đạt 100%, rồi mới commit `f7a0500` và merge về `main`.

## 4. Danh sách 7 việc thực hiện sau buổi học (Phần 6)

| # | Việc | Trạng thái | Ghi chú |
|---|---|---|---|
| 1 | Nộp biên bản sprint vào `docs/BienBanSprint.md` của repo | Đã hoàn thành | Đã merge qua nhánh `docs/sprint-review-va-kich-ban` |
| 2 | Bật Branch Protection cho nhánh `main` trên GitHub | Hướng dẫn cấu hình | `Settings → Branches → Add rule → main → Require a pull request before merging` |
| 3 | Chụp lịch sử Git có ≥ 2 nhánh đã merge | Đã hoàn thành | 3 nhánh đã merge, chèn ảnh thật vào báo cáo Word |
| 4 | Điền kịch bản demo 12 phút (`docs/KichBanDemo.md`) | Đã hoàn thành | Đủ 9 mục chuẩn bị, dàn bài 0–12 phút và 7 câu hỏi hội đồng |
| 5 | Chạy thử trọn vẹn kịch bản demo 2 lượt | Lên kế hoạch | Trước ngày bảo vệ 3 ngày |
| 6 | Nạp đủ ≥ 20 bản ghi dữ liệu thật tiếng Việt có dấu | Lên kế hoạch | Trước ngày bảo vệ 2 ngày |
| 7 | Cài bản Release đã ký lên máy demo | Lên kế hoạch | Trước ngày bảo vệ 1 ngày (dùng APK từ Lab A14) |
