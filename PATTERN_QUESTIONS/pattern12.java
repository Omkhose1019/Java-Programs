// A B C 
// D E F
// G H I

public class pattern12 {
    public static void main(String[] args) {

        int count = 0;
        char ch = 'A';
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {

                // System.out.print(ch++ + " ");

                System.out.print((char) ('A' + count) + " ");     // (typecasting)
                count++;            // same answer for both
            }
            System.out.println();
        }

    }
}
