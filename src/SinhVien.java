public class SinhVien {
    private String hoTen_141;
    private String maSV_141;
    private String ngaySinh_141;
    private String lop_141;

    public SinhVien(String hoTen_141, String maSV_141, String ngaySinh_141, String lop_141) {
        this.hoTen_141 = hoTen_141;
        this.maSV_141 = maSV_141;
        this.ngaySinh_141 = ngaySinh_141;
        this.lop_141 = lop_141;
    }

    public String getHoTen_141() { return hoTen_141; }
    public String getMaSV_141() { return maSV_141; }
    public String getNgaySinh_141() { return ngaySinh_141; }
    public String getLop_141() { return lop_141; }

    public void hienThiThongTin_141() {
        System.out.printf("Tên: %s, MSV: %s, Ngày sinh: %s, Lớp: %s%n",
                hoTen_141, maSV_141, ngaySinh_141, lop_141);
    }
}
