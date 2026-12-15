// 1 2 3
// 4 5 6 
// 6 5 4 
// 3 2 1

public class pattern10 {
    public static void main(String[] args) {

        int num = 1;
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i <= 2) {
                    System.out.print(num++ + " ");
                } else {
                    System.out.print(--num + " ");
                    // why not (num--) -> latest value of num while entering this body will be 7
                    // and have to print 6 5 4...
                }
            }
            System.out.println();
        }
    }
}
