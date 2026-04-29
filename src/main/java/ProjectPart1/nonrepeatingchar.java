package ProjectPart1;
import java.util.Scanner;

/*
Find the First Non-Repeating Character in a String: Given a string,
find and return the first non-repeating character. For example, in the string "abracadabra",
the first non-repeating character is 'c'.
*/
public class nonrepeatingchar {
    public static void main(String[] args) {

        String str;
        int k = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string");
        str = sc.nextLine();

        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            for (int j=i+1;j<str.length();j++){
                if(str.charAt(i)==str.charAt(j)){
                    break;
                }
                else {
                    k = j + 1;
                }
            }
            //System.out.println(k);
            if (k == str.length()) {
                System.out.println("First Non-repeating character in " + str + "is: " + ch);
                break;
            }
        }
    }

}
