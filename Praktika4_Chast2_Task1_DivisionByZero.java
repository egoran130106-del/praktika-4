public class Praktika4_Chast2_Task1_DivisionByZero {
    static void exceptionDemo() {
        try {
            System.out.println(2 / 0);
        } catch (ArithmeticException e) {
            System.out.println("Attempted division by zero");
        }
        System.out.println(2.0 / 0.0);
    }

    public static void main(String[] args) {
        exceptionDemo();
    }
}
