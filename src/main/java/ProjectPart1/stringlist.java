package ProjectPart1;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

/*
You have a list of strings and you want to keep only those that start with “A” and
you want to return  them in lower case".
*/

public class stringlist {

    static void main() {

        String[] strings = new String[5];
        Scanner sc = new Scanner(System.in);
        List<String> newList = new ArrayList<>();


        System.out.println("Enter 5 strings starting with capital letter: ");

        for (int i = 0; i < 5; i++) {
            System.out.println(i+1 + ". ");
            strings[i] = sc.nextLine();
        }
        IO.println("Your strings are as below:" );
        for (int i = 0; i < 5; i++) {
            IO.print(strings[i] + " ");
        }
        System.out.println();
        System.out.println("After removing all strings except those starting with \"A\", strings in lowercase are as below:");
        for (int i = 0; i < 5; i++) {
            if (!strings[i].isEmpty()) {
                if (strings[i].charAt(0) == 'A') {
                    newList.add(strings[i].toLowerCase());
                }
            }
        }

        for (int i = 0; i < newList.size(); i++) {
            IO.print(newList.get(i) + " ");
        }
    }
}
