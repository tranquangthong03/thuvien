import java.util.ArrayList;
import java.util.Scanner;

public class QuanLyMuonSach {
    private ArrayList<TheMuon> danhSachMuon_141 = new ArrayList<>();

    // Nhập thẻ mượn
    public void nhapTheMuon_141(Scanner sc_141) {
        System.out.print("Nhập số thẻ mượn: ");
        int n_141 = sc_141.nextInt();
        sc_141.nextLine();

        for (int i_141 = 0; i_141 < n_141; i_141++) {
            System.out.println("\nThẻ mượn thứ " + (i_141 + 1));
            System.out.print("Họ tên SV: ");
            String hoTen_141 = sc_141.nextLine();
            System.out.print("MSV: ");
            String maSV_141 = sc_141.nextLine();
            System.out.print("Ngày sinh: ");
            String ngaySinh_141 = sc_141.nextLine();
            System.out.print("Lớp: ");
            String lop_141 = sc_141.nextLine();

            SinhVien sv_141 = new SinhVien(hoTen_141, maSV_141, ngaySinh_141, lop_141);

            System.out.print("Số phiếu mượn: ");
            String soPhieuMuon_141 = sc_141.nextLine();
            System.out.print("Ngày mượn: ");
            String ngayMuon_141 = sc_141.nextLine();
            System.out.print("Hạn trả: ");
            String hanTra_141 = sc_141.nextLine();
            System.out.print("Số hiệu sách: ");
            String soHieuSach_141 = sc_141.nextLine();

            danhSachMuon_141.add(new TheMuon(soPhieuMuon_141, ngayMuon_141, hanTra_141, soHieuSach_141, sv_141));
        }
    }

    // Hiển thị tất cả thẻ mượn
    public void hienThiTatCa_141() {
        for (TheMuon tm_141 : danhSachMuon_141) {
            tm_141.hienThiThongTin_141();
            System.out.println("-----------------");
        }
    }

    // Danh sách sinh viên phải trả sách vào ngày cuối tháng
    public void hienThiHanCuoiThang_141(String ngayCuoiThang_141) {
        for (TheMuon tm_141 : danhSachMuon_141) {
            if (tm_141.getHanTra_141().equalsIgnoreCase(ngayCuoiThang_141)) {
                tm_141.hienThiThongTin_141();
                System.out.println("-----------------");
            }
        }
    }
}

