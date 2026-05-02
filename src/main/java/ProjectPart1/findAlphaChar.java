package ProjectPart1;
import java.util.Scanner;;
// Find out how many alpha characters are present in a string?

public class findAlphaChar {
    static void main() {

        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();

        System.out.println("Please enter a string, can include numbers and special characters: ");
        String str = sc.nextLine();
        char ch = ' ';
        int count = 0;

        for (int i = 0; i < str.length(); i++) {
            ch = str.charAt(i);
            if (Character.isLetter(ch)) {
                sb.append(ch);
                count++;
            }

        }
        if (count == 0) {
            System.out.println("There is no alphabetical character in the input string");
        }
        else {
            System.out.println("Total number of alphabets are: "+count);
            System.out.println("The alphabetical character in the input string is: " + sb.toString());
        }
    }
}
