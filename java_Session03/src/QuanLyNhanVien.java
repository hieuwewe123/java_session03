import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class QuanLyNhanVien {
    public static void menu() {
        Scanner sc = new Scanner(System.in);
        ArrayList<Double> dsLuong = new ArrayList<>();
        int choice;
        do {
            // In menu trước
            System.out.println("=== QUAN LY LUONG NHAN VIEN ===");
            System.out.println("1. Nhap luong nhan vien");
            System.out.println("2. Hien thi thong ke");
            System.out.println("3. Tinh tong tien thuong");
            System.out.println("4. Thoat");
            System.out.print("Lua chon cua ban: ");

            choice = sc.nextInt();  // ĐỌI NGƯỜI DÙNG NHẬP MỖI LẦN

            switch (choice) {
                case 1:
                    nhapLuong(sc,dsLuong);
                    break;
                case 2:
                    hienThiThongKe(dsLuong);
                    break;
                case 3:
                    tinhTienThuong(dsLuong);
                    break;
                case 4:
                    System.exit(0);  // Thoát đúng cách
                    break;
                default:
                    System.out.println("Lua chon khong hop le! Vui long chon lai.");
            }
        } while (true);
    }
    public static void hienThiThongKe(ArrayList<Double> ds) {
        // Bước 1: Kiểm tra có dữ liệu chưa
        if (ds.isEmpty()) {
            System.out.println("Chưa có dữ liệu");
            return;  // Thoát hàm luôn
        }

        // Bước 2: Tính các giá trị cần thiết
        int soNhanVien = ds.size();

        double tongLuong = 0;
        double luongMax = ds.get(0);   // Gán tạm phần tử đầu
        double luongMin = ds.get(0);

        for (int i = 0; i < ds.size(); i++) {
            double luong = ds.get(i);
            tongLuong += luong;

            if (luong > luongMax) {
                luongMax = luong;
            }
            if (luong < luongMin) {
                luongMin = luong;
            }
        }

        double luongTrungBinh = tongLuong / soNhanVien;

        // Bước 3: In kết quả đẹp
        System.out.println("=== THONG KE LUONG NHAN VIEN ===");
        System.out.println("So nhan vien da nhap: " + soNhanVien);
        System.out.printf("Luong trung binh: %.2f trieu\n", luongTrungBinh);
        System.out.printf("Luong cao nhat: %.2f trieu\n", luongMax);
        System.out.printf("Luong thap nhat: %.2f trieu\n", luongMin);
        System.out.printf("Tong tien luong: %.2f trieu\n", tongLuong);
    }
    public static void tinhTienThuong(ArrayList<Double> ds) {
        if (ds.isEmpty()) {
            System.out.println("Chua co du lieu de tinh thuong!");
            return;
        }

        double tongThuong = 0;

        for (double luong : ds) {
            double tyLeThuong;

            if (luong <= 5_000_000) {
                tyLeThuong = 0.05;
            } else if (luong <= 15_000_000) {
                tyLeThuong = 0.10;
            } else if (luong <= 50_000_000) {
                tyLeThuong = 0.15;
            } else if (luong <= 100_000_000) {
                tyLeThuong = 0.20;
            } else {
                tyLeThuong = 0.25;
            }

            tongThuong += luong * tyLeThuong;
        }

        System.out.println("=== TONG TIEN THUONG ===");
        System.out.printf("Tong so tien thuong phai tra: %.2f trieu dong\n", tongThuong);
    }
    public static void nhapLuong(Scanner sc, ArrayList<Double> ds) {
        System.out.println("=== NHAP LUONG NHAN VIEN (nhap -1 de ket thuc) ===");

        while (true) {
            System.out.print("Nhap luong (trieu VND): ");
            String input = sc.nextLine().trim();

            if (input.equals("-1")) {
                System.out.println("Ket thuc nhap lieu.");
                break;
            }

            if (input.isEmpty()) {
                System.out.println("Khong duoc de trong!");
                continue;
            }

            try {
                double luong = Double.parseDouble(input);

                if (luong < 0 || luong > 500_000_000) {
                    System.out.println("Luong khong hop le! Phai tu 0 - 500 trieu.");
                    continue;
                }

                ds.add(luong);

                // Phân loại thu nhập - SỬA ĐÚNG THỨ TỰ
                if (luong < 5_000_000) {
                    System.out.println("-> Thu nhap thap");
                } else if (luong <= 15_000_000) {
                    System.out.println("-> Thu nhap trung binh");
                } else if (luong <= 50_000_000) {
                    System.out.println("-> Thu nhap kha");
                } else {
                    System.out.println("-> Thu nhap cao");
                }

            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so hop le!");
            }
        }

        // In thống kê sau khi nhập xong
        if (!ds.isEmpty()) {
            System.out.println("Da nhap thanh cong " + ds.size() + " nhan vien.");
        }
    }

    public static void main(String[] args) {
        menu();
    }
}
