import java.util.Scanner;

public class Praktika4_Chast2_Task2_InputExceptions {
    static void exceptionDemo(Scanner scanner) {
        String input = scanner.next();
        try {
            int number = Integer.parseInt(input);
            System.out.println(2 / number);
        } catch (NumberFormatException e) {
            System.out.println("Invalid integer");
        } catch (ArithmeticException e) {
            System.out.println("Division by zero");
        }
    }

    public static void main(String[] args) {
        exceptionDemo(new Scanner(System.in));
    }
}
