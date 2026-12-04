import java.util.Scanner;

public class Praktika4_Chast1_Task9_ZeroOneSequences {
    static long count(int zeros, int ones, long[][] saved) {
        if (zeros == 0) {
            return 1;
        }
        if (ones < zeros - 1) {
            return 0;
        }
        if (ones == 0) {
            return 1;
        }
        if (saved[zeros][ones] != 0) {
            return saved[zeros][ones];
        }
        saved[zeros][ones] = count(zeros, ones - 1, saved)
                + count(zeros - 1, ones - 1, saved);
        return saved[zeros][ones];
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        if (a < 0 || b < 0) {
            System.out.println(0);
            return;
        }
        System.out.println(count(a, b, new long[a + 1][b + 1]));
    }
}
