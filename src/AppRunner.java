/**
 * Chương trình kiểm thử nhanh chạy bằng javac/java sau mỗi lần merge và gỡ xung đột.
 */
public class AppRunner {
    public static void main(String[] args) {
        MenuService service = new MenuService();
        service.themMonAn("Pho bo tai", 45000);
        service.themMonAn("Bun cha Ha Noi", 50000);
        System.out.println("Tong so mon: " + service.tongSoMon());
        for (MenuService.MonAn m : service.layTatCa()) {
            System.out.println(" - " + m);
        }
    }
}
