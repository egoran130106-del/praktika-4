import java.util.Scanner;

public class Praktika4_Chast2_Task7_ThrowsException {
    static String getDetails(String key) throws Exception {
        if (key.isEmpty()) {
            throw new Exception("Key set to empty string");
        }
        return "data for " + key;
    }

    static void printDetails(String key) throws Exception {
        System.out.println(getDetails(key));
    }

    static void getKey(Scanner scanner) throws Exception {
        printDetails(scanner.nextLine());
    }

    public static void main(String[] args) {
        try {
            getKey(new Scanner(System.in));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
