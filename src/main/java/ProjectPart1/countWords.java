package ProjectPart1;
import java.util.Scanner;
/*
Count the Number of Words in a String: Write a function to count the number of words in a given string
Words are separated by spaces or punctuation. For example, the input "Hello, world!" should return 2.
 */
public class countWords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter a statement with any number of punctuation marks: ");
        String statement = sc.nextLine();

        System.out.println("This statement contains " + wordscount(statement) + " words." );
    }

    public static int wordscount(String str) {

        if (str.length() == 0) {
            return 0;
        }

        if ( str == null || str.isEmpty()) {
            return 0;
        }

        String [] words = str.trim().split("[^a-zA-Z0-9]+");
        return  words.length;
    }

}
