public class pattern4 {
    public static void main(String[] args) {
        
        for(int i = 0;i<=4;i++){                // here no. of rows : 4 hence 4   (0,1,2,3,4) =5 
            for(int j = 0;j<=4;j++){            // here no. of columns : 4 hence 4 (0,1,2,3,4) =5

                System.out.print(i+" ");

                /* 0 0 0 0 
                 * 1 1 1 1
                 * 2 2 2 2
                 * 3 3 3 3
                 * 4 4 4 4
                 */



                System.out.print(j+" ");

                /* 0 1 2 3 4 
                 * 0 1 2 3 4
                 * 0 1 2 3 4 
                 * 0 1 2 3 4
                 */

                System.out.print(i+" ");
                System.out.print(j+" ");

                /*0 0 0 1 0 2 0 3 0 4 
                  1 0 1 1 1 2 1 3 1 4
                  2 0 2 1 2 2 2 3 2 4
                  3 0 3 1 3 2 3 3 3 4
                  4 0 4 1 4 2 4 3 4 4*/

            }
            System.out.println();                // this line because of next line for next row
        }
    }
}
