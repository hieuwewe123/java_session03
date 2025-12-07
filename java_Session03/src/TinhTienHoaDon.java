import java.util.Scanner;

public class TinhTienHoaDon {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String tenKhachHang;
        String tenSanPham;
        double giaSanPham;
        int soLuong;
        boolean laThanhVien;

        double thanhTien;
        double giamGia = 0;
        double tienVAT;
        double tongThanhToan;

        System.out.println("========================================");
        System.out.println("     CHƯƠNG TRÌNH TÍNH TIỀN HÓA ĐƠN");
        System.out.println("========================================");

        // Nhập thông tin khách hàng
        System.out.print("Nhập tên khách hàng: ");
        tenKhachHang = scanner.nextLine();

        System.out.print("Nhập tên sản phẩm: ");
        tenSanPham = scanner.nextLine();

        System.out.print("Nhập giá sản phẩm (VNĐ): ");
        giaSanPham = scanner.nextDouble();

        System.out.print("Nhập số lượng mua: ");
        soLuong = scanner.nextInt();

        System.out.print("Khách hàng có thẻ thành viên? (true/false): ");
        laThanhVien = scanner.nextBoolean();

        // Tính toán hóa đơn
        thanhTien = giaSanPham * soLuong;

        // Kiểm tra giảm giá cho thành viên
        if (laThanhVien) {
            giamGia = thanhTien * 0.1;  // Giảm 10%
        }

        // Tính VAT 8%
        tienVAT = (thanhTien - giamGia) * 0.08;

        // Tổng tiền phải trả
        tongThanhToan = thanhTien - giamGia + tienVAT;

        // In hóa đơn đẹp
        System.out.println("\n" + "=".repeat(50));
        System.out.println("               HÓA ĐƠN THANH TOÁN");
        System.out.println("=".repeat(50));
        System.out.printf("%-25s: %s%n", "Khách hàng", tenKhachHang);
        System.out.printf("%-25s: %s%n", "Sản phẩm", tenSanPham);
        System.out.printf("%-25s: %,d%n", "Số lượng", soLuong);
        System.out.printf("%-25s: %, .0f VNĐ%n", "Đơn giá", giaSanPham);
        System.out.println("-".repeat(50));
        System.out.printf("%-25s: %, .0f VNĐ%n", "Thành tiền", thanhTien);

        if (laThanhVien) {
            System.out.printf("%-25s: %, .0f VNĐ (Giảm 10%%)%n", "Giảm giá thành viên", giamGia);
        } else {
            System.out.printf("%-25s: 0 VNĐ (Không có giảm giá)%n", "Giảm giá");
        }

        System.out.printf("%-25s: %, .0f VNĐ (8%%)%n", "Tiền VAT", tienVAT);
        System.out.println("-".repeat(50));
        System.out.printf("%-25s: %, .0f VNĐ%n", "TỔNG THANH TOÁN", tongThanhToan);
        System.out.println("=".repeat(50));
        System.out.println("       CẢM ƠN QUÝ KHÁCH ĐÃ MUA HÀNG!");
        System.out.println("           Hẹn gặp lại quý khách ❤️");
        System.out.println("========================================");

        scanner.close();
    }
}