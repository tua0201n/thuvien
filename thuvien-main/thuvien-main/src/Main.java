import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc_2138 = new Scanner(System.in);
        QuanLyMuonSach qlms_2138 = new QuanLyMuonSach();

        while (true) {
            System.out.println("\n===== MENU THƯ VIỆN =====");
            System.out.println("1. Nhập thẻ mượn sách");
            System.out.println("2. Hiển thị tất cả thẻ mượn");
            System.out.println("3. Danh sách sinh viên cần trả sách vào ngày cuối tháng");
            System.out.println("4. Thoát");
            System.out.print("Chọn chức năng: ");

            int chon_2138 = sc_2138.nextInt();
            sc_2138.nextLine();

            switch (chon_2138) {
                case 1 -> qlms_2138.nhapTheMuon_2138(sc_2138);
                case 2 -> qlms_2138.hienThiTatCa_2138();
                case 3 -> {
                    System.out.print("Nhập ngày cuối tháng (dd/MM/yyyy): ");
                    String ngayCuoiThang_2138 = sc_2138.nextLine();
                    qlms_2138.hienThiHanCuoiThang_2138(ngayCuoiThang_2138);
                }
                case 4 -> {
                    System.out.println("Thoát chương trình.");
                    sc_2138.close();
                    return;
                }
                default -> System.out.println("❗ Lựa chọn không hợp lệ!");
            }
        }
    }
}