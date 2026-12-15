// 1 2 3 
// 1 2 3
// 4 5 6
// 7 8 9



public class pattern9 {
    public static void main(String[] args) {
        
         int num = 4;
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i <= 2) {
                    System.out.print(j + " ");
                } else {
                    System.out.print(num++ +" ");
                }
            }
            System.out.println();
            
        }
    }
}
