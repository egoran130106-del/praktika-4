import java.util.Scanner;

public class Praktika4_Chast2_Task5_ThrowException {
    static String getDetails(String key) {
        if (key == null) {
            throw new NullPointerException("null key in getDetails");
        }
        return "data for " + key;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String key = scanner.nextLine();
        if (key.isEmpty()) {
            key = null;
        }
        try {
            System.out.println(getDetails(key));
        } catch (NullPointerException e) {
            System.out.println(e.getMessage());
        }
    }
}
