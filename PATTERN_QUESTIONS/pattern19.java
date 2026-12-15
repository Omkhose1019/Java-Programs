// A B C 
// C B A
// a b c
// c b a

// trying different way to  prtint pattern

class Demo {

    static void Repeat(char ch) {
        for (int i = 0; i <= 1; i++) {
            for (int j = 0; j < 3; j++) {
                if (i == 0) {
                    System.out.print(ch++ + " ");
                } else {
                    System.out.print(--ch + " ");
                }
            }
            System.out.println();
        }
    }

}

public class pattern19 {
    public static void main(String[] args) {

        Demo.Repeat('A');
        Demo.Repeat('a');
    }
}
