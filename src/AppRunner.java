public class AppRunner {
    public static void main(String[] args) {
        MenuService service = new MenuService();
        service.themMonAn("Pho bo tai", 45000, "mon1.jpg", "Mon nuoc");
        service.themMonAn("Bun cha Ha Noi", 50000, "mon2.jpg", "Mon kho");
        service.themMonAn("Tra dao cam sa", 30000, "mon5.jpg", "Do uong");
        service.capNhatGia("Pho bo tai", 48000);
        System.out.println("Tong so mon: " + service.tongSoMon());
        System.out.println("Tim 'Pho': " + service.timKiemTheoTen("Pho").size() + " ket qua");
        System.out.println("Loc <= 48000: " + service.locTheoGiaToiDa(48000).size() + " mon");
        for (MenuService.MonAn m : service.layTatCa()) {
            System.out.println(" - " + m);
        }
    }
}
