public class AppRunner {
    public static void main(String[] args) {
        MenuService service = new MenuService();
        service.themMonAn("Pho bo tai", 45000, "mon1.jpg");
        service.themMonAn("Bun cha Ha Noi", 50000, "mon2.jpg");
        service.capNhatGia("Pho bo tai", 48000);
        System.out.println("Tong so mon: " + service.tongSoMon());
        for (MenuService.MonAn m : service.layTatCa()) {
            System.out.println(" - " + m);
        }
    }
}
