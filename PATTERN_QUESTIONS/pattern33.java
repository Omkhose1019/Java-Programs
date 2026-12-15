// 1A 2B 3C 4C
// 1A 2B 3C 4C
// 1A 2B 3C 4C
// 1A 2B 3C 4C


public class pattern33 {
    public static void main(String[] args) {

        int num = 1;
        char ch = 'A';

        for (int i = 0; i <= 3; i++) {
            for (int j = 0; j <= 2; j++) {

                System.out.print(num++ + "" + ch++ + " ");
            }
            System.out.print(num +""+'C');      // for 4th column logic 
            System.out.println();               // because from this line next row beguns
            num = 1;
            ch = 'A';
        }
    }
}
