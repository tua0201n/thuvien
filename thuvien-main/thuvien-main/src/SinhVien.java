public class SinhVien {
    private String hoTen_2138;
    private String maSV_2138;
    private String ngaySinh_2138;
    private String lop_2138;

    public SinhVien(String hoTen_2138, String maSV_2138, String ngaySinh_2138, String lop_2138) {
        this.hoTen_2138 = hoTen_2138;
        this.maSV_2138 = maSV_2138;
        this.ngaySinh_2138 = ngaySinh_2138;
        this.lop_2138 = lop_2138;
    }

    public String getHoTen_2138() { return hoTen_2138; }
    public String getMaSV_2138() { return maSV_2138; }
    public String getNgaySinh_2138() { return ngaySinh_2138; }
    public String getLop_2138() { return lop_2138; }

    public void hienThiThongTin_2138() {
        System.out.printf("Tên: %s, MSV: %s, Ngày sinh: %s, Lớp: %s%n",
                hoTen_2138, maSV_2138, ngaySinh_2138, lop_2138);
    }
}