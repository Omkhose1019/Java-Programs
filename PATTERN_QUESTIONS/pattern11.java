// 1 2 3 
// 3 2 1
// 1 2 3
// 3 2 1


public class pattern11 {
    public static void main(String[] args) {

        int num = 3;
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i % 2 != 0) {
                    System.out.print(j+" ");
                } else {
                    System.out.print(num-- + " ");
                }
            }
            System.out.println();
            num = 3;
        }
    }
}
