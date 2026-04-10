import java.util.Scanner;
public class PalindromeCheck {
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc .nextLine();
        String cleanStr = str.replaceAll("\\s+", "").toLowercase();
        if (isPalindrome(cleanStr)) {
            System.out.println("\"" + str + "\" is a Palindrome");
        } else {
            System.out.println("\"" + str + "\" is not a Palindrome");
        }
        sc.close();
    }
    public static boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;
        while (left < right) {
            if (s.charAt(left) != charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}