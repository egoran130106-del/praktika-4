import java.util.Scanner;

public class Praktika4_Chast1_Task10_ReverseNumber {
    static long reverse(long number, long result) {
        if (number == 0) {
            return result;
        }
        return reverse(number / 10, result * 10 + number % 10);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long number = scanner.nextLong();
        System.out.println(reverse(number, 0));
    }
}
