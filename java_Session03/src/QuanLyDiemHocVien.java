import java.util.ArrayList;
import java.util.Scanner;

public class QuanLyDiemHocVien {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Double> scores = new ArrayList<>();

        while (true) {
            // Hiển thị menu
            System.out.println("\n=== QUẢN LÝ ĐIỂM HỌC VIÊN ===");
            System.out.println("1. Nhập điểm học viên");
            System.out.println("2. Hiển thị thống kê");
            System.out.println("3. Thoát chương trình");
            System.out.print("Chọn chức năng (1-3): ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số từ 1 đến 3!");
                continue;
            }

            // Xử lý lựa chọn bằng switch-case
            switch (choice) {
                case 1:
                    nhapDiemHocVien(scanner, scores);
                    break;
                case 2:
                    hienThiThongKe(scores);
                    break;
                case 3:
                    System.out.println("Chương trình kết thúc!");
                    System.exit(0);
                default:
                    System.out.println("Lựa chọn không hợp lệ! Vui lòng chọn lại.");
            }
        }
    }

    private static void nhapDiemHocVien(Scanner scanner, ArrayList<Double> scores) {
        System.out.println("\n=== NHẬP ĐIỂM HỌC VIÊN ===");
        System.out.println("Nhập điểm (0-10, nhập -1 để kết thúc):");

        while (true) {
            double score;
            try {
                score = Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Điểm không hợp lệ! Vui lòng nhập lại:");
                continue;
            }

            // Kiểm tra điều kiện dừng
            if (score == -1) {
                break;
            }

            // Kiểm tra điểm hợp lệ
            if (score < 0 || score > 10) {
                System.out.println("Điểm phải từ 0 đến 10! Vui lòng nhập lại:");
                continue;
            }

            // Thêm điểm vào danh sách
            scores.add(score);

            // Xếp loại học lực
            String xepLoai;
            if (score < 5) {
                xepLoai = "Yếu";
            } else if (score < 7) {
                xepLoai = "Trung Bình";
            } else if (score < 8) {
                xepLoai = "Khá";
            } else if (score < 9) {
                xepLoai = "Giỏi";
            } else {
                xepLoai = "Xuất sắc";
            }

            System.out.printf("Điểm: %.1f - Xếp loại: %s\n", score, xepLoai);
        }
    }

    private static void hienThiThongKe(ArrayList<Double> scores) {
        System.out.println("\n=== THỐNG KÊ ===");

        // Kiểm tra dữ liệu
        if (scores.isEmpty()) {
            System.out.println("Chưa có dữ liệu");
            return;
        }

        double sum = 0;
        double max = scores.get(0);
        double min = scores.get(0);
        int count = scores.size();

        // Tính tổng, max, min bằng foreach
        for (double score : scores) {
            sum += score;
            if (score > max) {
                max = score;
            }
            if (score < min) {
                min = score;
            }
        }

        double average = sum / count;

        // Hiển thị thông tin
        System.out.println("Số học viên: " + count);
        System.out.printf("Điểm trung bình: %.2f\n", average);
        System.out.printf("Điểm cao nhất: %.1f\n", max);
        System.out.printf("Điểm thấp nhất: %.1f\n", min);
    }
}