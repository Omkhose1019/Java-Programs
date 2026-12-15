// try-catch

import java.io.IOException;
import java.util.*;

public class Try_Catch1 {

    static void fun() {

        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y = sc.nextInt();

        System.out.println("Start Fun");
        try {
            System.out.println(x / y);

            // try block → Code that might throw an exception goes here.
            // risky code that might throw an exception

        } catch (ArithmeticException e) {
            System.out.println("Please Give Value Of Y" + "'Except Zero'");
            y = sc.nextInt();
            try {
                System.out.println(x / y);                                      // Nested try-catch...
            } catch (ArithmeticException er) {
                System.out.println("YOU CAN'T WRITE 0 AS VALUE OF Y ");
            }
            // catch block → Code that handles that exception goes here.

        }
        System.out.println("End Fun");

    }

    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // If you want, I can explain why Java does not automatically share local
        // variables between methods
        // — it’s linked to stack frames. Would you like me to go into that?

        System.out.println("Start Main");
        fun();
        System.out.println("End Main ");
    }
}
