package ProjectPart1;
import java.util.Scanner;
/*
Create a method to count how many vowels are present in a string “documentation”
 */
public class code6 {
    public static void main(String[] args) {

        String str = "documentation";
        int count = 0;
        //System.out.println("Please enter a string: ");
        //Scanner sc = new Scanner(System.in);
        //str = sc.nextLine();
        //str = str.toLowerCase();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch == 'a' || ch == 'i' || ch == 'o' || ch == 'u' || ch == 'e' ) {
                count++;
                IO.print(ch + " ");
            }
        }
        System.out.println(" - documentation has " + count + " vowels.");


    }
}
