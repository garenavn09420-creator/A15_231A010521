public class MenuTest {
    public static void main(String[] args) {
        MenuService s = new MenuService();
        s.themMonAn("Com tam", 40000, "mon3.jpg", "Mon chinh");
        if (s.tongSoMon() != 1) throw new AssertionError("Expected 1");
        if (!s.capNhatGia("Com tam", 42000)) throw new AssertionError("Update failed");
        if (s.locTheoGiaToiDa(45000).size() != 1) throw new AssertionError("Filter failed");
        if (!s.xoaMonAn("Com tam")) throw new AssertionError("Delete failed");
        System.out.println("ALL MENU TESTS PASSED!");
    }
}
