import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Integer> validNumbers  = new ArrayList<>();
        int           invalidCount  = 0;

        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║   CHUYỂN ĐỔI CHUỖI SANG SỐ NGUYÊN      ║");
        System.out.println("╚══════════════════════════════════════════╝");
        System.out.println("Nhập các chuỗi (gõ 'exit' để kết thúc):");
        System.out.println("─".repeat(44));

        int stt = 1;
        while (true) {
            System.out.printf("[%2d] Nhập: ", stt++);
            String input = sc.nextLine().trim();

            // Điều kiện kết thúc
            if (input.equalsIgnoreCase("exit")) break;

            try {
                int number = Integer.parseInt(input);
                validNumbers.add(number);
                System.out.println("     ✔ Hợp lệ → số nguyên: " + number);
            } catch (NumberFormatException e) {
                invalidCount++;
                System.out.println("     ✘ Không hợp lệ: \"" + input + "\" không phải số nguyên.");
            }
        }

        // ── Thống kê kết quả ──
        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║              KẾT QUẢ THỐNG KÊ           ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.printf( "║  Tổng số chuỗi đã nhập  : %-14d║%n",
                validNumbers.size() + invalidCount);
        System.out.printf( "║  ✔ Số chuỗi hợp lệ      : %-14d║%n", validNumbers.size());
        System.out.printf( "║  ✘ Số chuỗi không hợp lệ: %-14d║%n", invalidCount);
        System.out.println("╠══════════════════════════════════════════╣");

        if (validNumbers.isEmpty()) {
            System.out.println("║  Danh sách số nguyên: (trống)            ║");
        } else {
            System.out.println("║  Danh sách số nguyên hợp lệ:             ║");
            for (int i = 0; i < validNumbers.size(); i++) {
                System.out.printf("║    %2d. %-35d║%n", i + 1, validNumbers.get(i));
            }

            // Tính thêm tổng và trung bình
            int sum = 0;
            for (int n : validNumbers) sum += n;
            double avg = (double) sum / validNumbers.size();

            System.out.println("╠══════════════════════════════════════════╣");
            System.out.printf( "║  Tổng   : %-31d║%n", sum);
            System.out.printf( "║  TB     : %-31.2f║%n", avg);
        }

        System.out.println("╚══════════════════════════════════════════╝");

        sc.close();
    }
}