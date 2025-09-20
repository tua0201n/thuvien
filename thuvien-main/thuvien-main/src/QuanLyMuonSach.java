import java.util.ArrayList;
import java.util.Scanner;

public class QuanLyMuonSach {
    private ArrayList<TheMuon> danhSachMuon_2138 = new ArrayList<>();

    // Nhập thẻ mượn
    public void nhapTheMuon_2138(Scanner sc_2138) {
        System.out.print("Nhập số thẻ mượn: ");
        int n_2138 = sc_2138.nextInt();
        sc_2138.nextLine();

        for (int i_2138 = 0; i_2138 < n_2138; i_2138++) {
            System.out.println("\nThẻ mượn thứ " + (i_2138 + 1));
            System.out.print("Họ tên SV: ");
            String hoTen_2138 = sc_2138.nextLine();
            System.out.print("MSV: ");
            String maSV_2138 = sc_2138.nextLine();
            System.out.print("Ngày sinh: ");
            String ngaySinh_2138 = sc_2138.nextLine();
            System.out.print("Lớp: ");
            String lop_2138 = sc_2138.nextLine();

            SinhVien sv_2138 = new SinhVien(hoTen_2138, maSV_2138, ngaySinh_2138, lop_2138);

            System.out.print("Số phiếu mượn: ");
            String soPhieuMuon_2138 = sc_2138.nextLine();
            System.out.print("Ngày mượn: ");
            String ngayMuon_2138 = sc_2138.nextLine();
            System.out.print("Hạn trả: ");
            String hanTra_2138 = sc_2138.nextLine();
            System.out.print("Số hiệu sách: ");
            String soHieuSach_2138 = sc_2138.nextLine();

            danhSachMuon_2138.add(new TheMuon(soPhieuMuon_2138, ngayMuon_2138, hanTra_2138, soHieuSach_2138, sv_2138));
        }
    }

    // Hiển thị tất cả thẻ mượn
    public void hienThiTatCa_2138() {
        for (TheMuon tm_2138 : danhSachMuon_2138) {
            tm_2138.hienThiThongTin_2138();
            System.out.println("-----------------");
        }
    }

    // Danh sách sinh viên phải trả sách vào ngày cuối tháng
    public void hienThiHanCuoiThang_2138(String ngayCuoiThang_2138) {
        for (TheMuon tm_2138 : danhSachMuon_2138) {
            if (tm_2138.getHanTra_2138().equalsIgnoreCase(ngayCuoiThang_2138)) {
                tm_2138.hienThiThongTin_2138();
                System.out.println("-----------------");
            }
        }
    }
}