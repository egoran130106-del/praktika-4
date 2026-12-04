import java.util.Scanner;

public class Praktika4_Chast2_Task4_Finally {
    static void exceptionDemo(Scanner scanner) {
        try {
            int number = Integer.parseInt(scanner.next());
            System.out.println(2 / number);
        } catch (NumberFormatException e) {
            System.out.println("Invalid integer");
        } catch (ArithmeticException e) {
            System.out.println("Division by zero");
        } finally {
            System.out.println("Finished");
        }
    }

    public static void main(String[] args) {
        exceptionDemo(new Scanner(System.in));
    }
}
