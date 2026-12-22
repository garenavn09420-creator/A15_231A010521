import java.util.ArrayList;
import java.util.List;

/**
 * Dịch vụ quản lý thực đơn cho hệ thống đồ án INT4211.
 */
public class MenuService {

    public static class MonAn {
        public final String ten;
        public int gia;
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

    public void themMonAn(String ten, int gia, String anh) {
        danhSach.add(new MonAn(ten, gia, anh, "Mon chinh"));
    }

    public boolean capNhatGia(String ten, int giaMoi) {
        for (MonAn m : danhSach) {
            if (m.ten.equalsIgnoreCase(ten)) {
                m.gia = giaMoi;
                return true;
            }
        }
        return false;
    }

    public boolean xoaMonAn(String ten) {
        return danhSach.removeIf(m -> m.ten.equalsIgnoreCase(ten));
    }

    public List<MonAn> layTatCa() {
        return new ArrayList<>(danhSach);
    }

    public int tongSoMon() {
        return danhSach.size();
    }
}
