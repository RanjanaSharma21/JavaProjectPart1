package ProjectPart1;
import java.util.*;

//How can you remove all duplicates from ArrayList?

public class duplicatearraylist {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the list");
        int size = sc.nextInt();
        sc.nextLine();

        String[] strings = new String[size];
        System.out.println("Enter " + size + " strings:");
        for (int i = 0; i < size; i++) {
            strings[i] = sc.nextLine();
        }

        // 4. Remove duplicates
        // LinkedHashSet automatically ignores duplicates and keeps the order
        LinkedHashSet<String> set = new LinkedHashSet<>(Arrays.asList(strings));

        // Convert the set back to an array
        String[] uniqueStrings = set.toArray(new String[0]);

        // Display results
        System.out.println("\nArray after removing duplicates:");
        for (String s : uniqueStrings) {
            System.out.println(s);
        }
    }
}
