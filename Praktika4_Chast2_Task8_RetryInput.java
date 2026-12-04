import java.util.Scanner;

public class Praktika4_Chast2_Task8_RetryInput {
    static String getDetails(String key) throws Exception {
        if (key.isEmpty()) {
            throw new Exception("Key set to empty string");
        }
        return "data for " + key;
    }

    static void printDetails(String key) throws Exception {
        System.out.println(getDetails(key));
    }

    static void getKey(Scanner scanner) {
        while (scanner.hasNextLine()) {
            try {
                printDetails(scanner.nextLine());
                return;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        getKey(new Scanner(System.in));
    }
}
