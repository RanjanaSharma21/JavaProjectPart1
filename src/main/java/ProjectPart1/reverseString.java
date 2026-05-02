package ProjectPart1;
import java.util.Scanner;

/*
Reverse a String: Write a function to reverse a given string.
For example, given the input "Hello", the output should be "olleH".
 */
public class reverseString
{
    public static void main(String[] args)
    {
        String str ;
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();

        System.out.println("Enter a string: ");
        str = sc.nextLine();

        for (int i = str.length() - 1; i >= 0 ; i--)
            {
            sb.append(str.charAt(i));
            }
        str = sb.toString();
        System.out.println("The reverse string is: " + str);

    }
}
