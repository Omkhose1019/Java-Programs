
// 4 
// 4 3
// 4 3 2
// 4 3 2 1


public class pattern35 {
    public static void main(String[] args) {
        
        int row = 4;
        int num = 4;
        for(int i = 0;i<row;i++) {
            for(int j = 0;j<=i;j++) {

                System.out.print(num-- +" ");
            }
            System.out.println();
            num=4;
        }
    }
}
