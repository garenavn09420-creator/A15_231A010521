import java.util.ArrayList;
import java.util.List;

/**
 * Dịch vụ quản lý thực đơn cho hệ thống đồ án INT4211 (dùng thực hành nhánh & gỡ xung đột Git).
 */
public class MenuService {

    public static class MonAn {
        public final String ten;
        public final int gia;
        public final String anh;
        public final String danhMuc;

        public MonAn(String ten, int gia, String anh, String danhMuc) {
            this.ten = ten;
            this.gia = gia;
            this.anh = anh;
            this.danhMuc = danhMuc;
        }

        @Override
        public String toString() {
            return ten + " (" + gia + " d) [" + danhMuc + "] - " + anh;
        }
    }

    private final List<MonAn> danhSach = new ArrayList<>();

    public void themMonAn(String ten, int gia) {
        danhSach.add(new MonAn(ten, gia, "default.jpg", "Mon chinh"));
    }

    public List<MonAn> layTatCa() {
        return new ArrayList<>(danhSach);
    }

    public int tongSoMon() {
        return danhSach.size();
    }
}
