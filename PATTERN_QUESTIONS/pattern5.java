public class pattern5 {
    public static void main(String[] args) {
        
        int num = 1;
        for(int i =0;i<4;i++) {
            for(int j=0;j<4;j++){

                System.out.println(num+" ");
               
                /* 1 1 1 1
                 * 1 1 1 1
                 * 1 1 1 1
                 * 1 1 1 1
                 */
               
                 System.out.print(num+++" ");

                /*1 2 3 4 
                  5 6 7 8 
                  9 10 11 12
                  13 14 15 16 */
            }
            System.out.println();
        }
    }
}
