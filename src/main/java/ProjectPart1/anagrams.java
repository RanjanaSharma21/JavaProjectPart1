package ProjectPart1;
import java.util.Arrays;
import java.util.Scanner;

/*
Check if Two Strings are Anagrams: Given two strings, determine if they are anagrams,
 meaning they contain the same characters in a different order. For example,
 "listen" and "silent" are anagrams.
 */
public class anagrams {
    public static void main(String[] args) {

        String str1, str2;
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();
        System.out.println("Enter first string: ");
        str1 = sc.nextLine();
        System.out.println("Enter second string: ");
        str2 = sc.nextLine();

        if ( (str1.toLowerCase()).equals(str2.toLowerCase()) ) {
            System.out.println("The strings are equal, not anagrams. Enter two different strings.");
        }
        else if (str1.length() != str2.length()) {
            System.out.println("Strings are not the same length, can't be anagrams.");
        }
        else {
            str1 = str1.replaceAll("\\s+", "");
            str2 = str2.replaceAll("\\s+", "");

            str1 = str1.toLowerCase();
            str2 = str2.toLowerCase();

            char[] Array1 = str1.toCharArray();
            char[] Array2 = str2.toCharArray();

            Arrays.sort(Array1);
            Arrays.sort(Array2);

            if (Arrays.equals(Array1, Array2)) {
                System.out.println("The strings are anagrams.");
            }
            else {
                System.out.println("The strings are not anagrams.");
            }
        }



    }
}
