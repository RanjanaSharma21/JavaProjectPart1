package ProjectPart1;
import java.util.Scanner;
/*
Check if a String is Palindrome: Determine whether a given string is a palindrome,
which means it reads the same forwards and backward. For example, "madam" is a palindrome.
 */
public class palindromeString {
    public static void main(String[] args) {

        String str, reversed = "";
        System.out.println("Enter a string: ");
        Scanner sc = new Scanner(System.in);
        str = sc.nextLine();

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < str.length(); i++ ) {
            sb.append(str.charAt(i));
        }

        reversed = sb.reverse().toString();

        if (str.equals(reversed)) {
            System.out.println("The string is Palindrome");
        }
        else {
            System.out.println("The string is not Palindrome");
        }
    }
}
