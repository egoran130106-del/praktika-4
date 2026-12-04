import java.util.Scanner;

public class Praktika4_Chast1_Task8_Palindrome {
    static boolean isPalindrome(String word, int left, int right) {
        if (left >= right) {
            return true;
        }
        if (word.charAt(left) != word.charAt(right)) {
            return false;
        }
        return isPalindrome(word, left + 1, right - 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String word = scanner.next();
        System.out.println(isPalindrome(word, 0, word.length() - 1) ? "YES" : "NO");
    }
}
