# Lab A15 – Sprint Review đồ án & Làm việc chung trên Git (`A15_231A010521`)

- **Sinh viên:** Lê Hoàng Thiện Nhân (`231A010521`)
- **Học phần:** INT4211 – Lập trình trên các thiết bị di động (Tuần 15)
- **Repository:** https://github.com/garenavn09420-creator/A15_231A010521

## Cấu trúc repository
- `.gitignore` — Chuẩn dự án Android (chặn `**/build/`, `.gradle/`, `local.properties`, `*.apk`, `*.jks`, `keystore.properties`, `google-services.json`).
- `docs/BienBanSprint.md` — Biên bản Sprint Review đầy đủ 7 mục kèm số liệu và bằng chứng commit thật.
- `docs/KichBanDemo.md` — Kịch bản bảo vệ đồ án 12 phút, checklist 9 bước chuẩn bị và bảng 7 câu hỏi hội đồng.
- `docs/PhanCongVaDongGop.md` — Bảng phân công, tổng hợp số commit và nhật ký gỡ xung đột thật.
- `src/MenuService.java`, `src/AppRunner.java`, `src/MenuTest.java` — Mã nguồn thực hành quy trình nhánh Git và gỡ xung đột.

## Quy trình nhánh đã thực hiện (3 nhánh merge vào `main`, 16 commits)
1. `feat/quan-ly-mon-an` — Thêm tham số ảnh, cập nhật giá, xóa món → merge vào `main` (`1a95c4e`).
2. `feat/loc-va-tim-kiem` — Thêm danh mục, tìm kiếm, lọc giá → chủ động tạo & gỡ xung đột thật với `main` tại `src/MenuService.java` (`f7a0500`) bằng cách gộp cả 2 nhánh → chạy `MenuTest` đạt 100% → merge vào `main` (`f42c788`).
3. `docs/sprint-review-va-kich-ban` — Bổ sung trọn bộ tài liệu Sprint Review, Kịch bản bảo vệ 12 phút và Bảng phân công → merge vào `main`.

## Lệnh kiểm tra nhanh
```powershell
git log --oneline --graph --all --decorate
git shortlog -sn --all
git check-ignore -v app/build/ doan.jks keystore.properties local.properties
```
