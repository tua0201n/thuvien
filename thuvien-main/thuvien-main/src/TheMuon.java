public class TheMuon {
    private String soPhieuMuon_2138;
    private String ngayMuon_2138;
    private String hanTra_2138;
    private String soHieuSach_2138;
    private SinhVien sinhVien_2138;

    public TheMuon(String soPhieuMuon_2138, String ngayMuon_2138, String hanTra_2138,
                   String soHieuSach_2138, SinhVien sinhVien_2138) {
        this.soPhieuMuon_2138 = soPhieuMuon_2138;
        this.ngayMuon_2138 = ngayMuon_2138;
        this.hanTra_2138 = hanTra_2138;
        this.soHieuSach_2138 = soHieuSach_2138;
        this.sinhVien_2138 = sinhVien_2138;
    }

    public String getHanTra_2138() { return hanTra_2138; }

    public void hienThiThongTin_2138() {
        sinhVien_2138.hienThiThongTin_2138();
        System.out.printf("Số phiếu mượn: %s, Ngày mượn: %s, Hạn trả: %s, Số hiệu sách: %s%n",
                soPhieuMuon_2138, ngayMuon_2138, hanTra_2138, soHieuSach_2138);
    }
}