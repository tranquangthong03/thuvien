import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc_141 = new Scanner(System.in);
        QuanLyMuonSach qlms_141 = new QuanLyMuonSach();

        while (true) {
            System.out.println("\n===== MENU THƯ VIỆN =====");
            System.out.println("1. Nhập thẻ mượn sách");
            System.out.println("2. Hiển thị tất cả thẻ mượn");
            System.out.println("3. Danh sách sinh viên cần trả sách vào ngày cuối tháng");
            System.out.println("4. Thoát");
            System.out.print("Chọn chức năng: ");

            int chon_141 = sc_141.nextInt();
            sc_141.nextLine();

            switch (chon_141) {
                case 1 -> qlms_141.nhapTheMuon_141(sc_141);
                case 2 -> qlms_141.hienThiTatCa_141();
                case 3 -> {
                    System.out.print("Nhập ngày cuối tháng (dd/MM/yyyy): ");
                    String ngayCuoiThang_141 = sc_141.nextLine();
                    qlms_141.hienThiHanCuoiThang_141(ngayCuoiThang_141);
                }
                case 4 -> {
                    System.out.println("Thoát chương trình.");
                    sc_141.close();
                    return;
                }
                default -> System.out.println("❗ Lựa chọn không hợp lệ!");
            }
        }
    }
}
