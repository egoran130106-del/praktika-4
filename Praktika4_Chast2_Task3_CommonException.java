import java.util.Scanner;

public class Praktika4_Chast2_Task3_CommonException {
    static void exceptionDemo(Scanner scanner) {
        try {
            int number = Integer.parseInt(scanner.next());
            System.out.println(2 / number);
        } catch (Exception e) {
            System.out.println("Input or division error: " + e.getClass().getSimpleName());
        }
    }

    public static void main(String[] args) {
        exceptionDemo(new Scanner(System.in));
    }
}
