public class TheMuon {
    private String soPhieuMuon_141;
    private String ngayMuon_141;
    private String hanTra_141;
    private String soHieuSach_141;
    private SinhVien sinhVien_141;

    public TheMuon(String soPhieuMuon_141, String ngayMuon_141, String hanTra_141,
                   String soHieuSach_141, SinhVien sinhVien_141) {
        this.soPhieuMuon_141 = soPhieuMuon_141;
        this.ngayMuon_141 = ngayMuon_141;
        this.hanTra_141 = hanTra_141;
        this.soHieuSach_141 = soHieuSach_141;
        this.sinhVien_141 = sinhVien_141;
    }

    public String getHanTra_141() { return hanTra_141; }

    public void hienThiThongTin_141() {
        sinhVien_141.hienThiThongTin_141();
        System.out.printf("Số phiếu mượn: %s, Ngày mượn: %s, Hạn trả: %s, Số hiệu sách: %s%n",
                soPhieuMuon_141, ngayMuon_141, hanTra_141, soHieuSach_141);
    }
}
