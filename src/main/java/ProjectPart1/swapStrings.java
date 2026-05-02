package ProjectPart1;

import java.util.Scanner;
/*
Write a program to swap 2 String without a temporary variable?
 */
public class swapStrings {
    static void main() {

        int x = 2;
        int y = 3;
        Scanner input = new Scanner(System.in);
        System.out.println("Input first integer: ");
        x = input.nextInt();
        System.out.println("Input second integer: ");
        y = input.nextInt();
        System.out.println("You entered");
        System.out.println("X is: " + x );
        System.out.println("Y is: " + y );
        x = x + y;
        y = x - y;
        x = x - y;
        System.out.println("After swaping the value");
        System.out.println("X is: " + x );
        System.out.println("Y is: " + y );


    }
}
