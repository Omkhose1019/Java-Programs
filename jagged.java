/*class array{

        public static void main(String[] args){

                int empID[] = new int[3];       // if dont write like this emp[] ...error incompatible type array can not converted to int

                empID[0] = 10;
                empID[1] = 20;
                empID[2] = 30;

                System.out.println(empID[0]);
                System.out.println(empID[1]);
                System.out.println(empID[2]);
        }
}*/

/*class array{

        public static void main(String[] args){

                int empID[] = new int[3];        // deffault value of integer is 0
                                                 // output : 0 0 0
                System.out.println(empID[0]);
                System.out.println(empID[1]);
                System.out.println(empID[2]);

                empID[0] = 10;
                empID[1] = 20;
                empID[2] = 30;

        }

}*/

/*class array{

        public static void main(String[] args){

                int empID[] = new int[3];        // deffault value of integer is 0
                                                 
                System.out.println(empID[0]);
                System.out.println(empID[1]);
                System.out.println(empID[2]);

                empID[0] = 10;
                empID[1] = 20;
                empID[2] = 30;

                System.out.println(empID[0]);
                System.out.println(empID[1]);
                System.out.println(empID[2]);          // output : 0 0 0 10 20 30


        }
}*/

/*class array{

        public static void main(String[] args){

                float empID[] = new float[3];        // deffault value of float is 0.0

                System.out.println(empID[0]);        // output : 0.0 0.0 0.0
                System.out.println(empID[1]);
                System.out.println(empID[2]);

                empID[0] = 10;
                empID[1] = 20;
                empID[2] = 30;

        }

}*/

/*class array{

        public static void main(String[] args){

                char empID[] = new char[3];        // deffault value of char is _ _ _(space)

                System.out.println(empID[0]);       // output : 
                System.out.println(empID[1]);
                System.out.println(empID[2]);

                empID[0] = 10;
                empID[1] = 20;
                empID[2] = 30;

        }

}*/

/*class array{
        public static void main(String[] args){

                char empID[] = new char[3]; 
                
                empID[0] = 'A' ;
                empID[1] = 'B' ;
                empID[2] = 'C' ;
                                                      // output : A B C
                System.out.println(empID[0]);
                System.out.println(empID[1]);
                System.out.println(empID[2]);
        }

}*/

/*class array{

        public static void main(String[] args){

               int  empID[] = {10,20,30};            //  we can also use this method to initialize array

                System.out.println(empID[0]);        // output : 10 20 30
                System.out.println(empID[1]);
                System.out.println(empID[2]);

                empID[0] = 10;
                empID[1] = 20;
                empID[2] = 30;

        }

}*/

/*class array{

        public static void main(String[] args){

               int  empID[] = new int[]{10,20,30};        //  we can also use this method to initialize array

                System.out.println(empID[0]);             // output : 10 20 30
                System.out.println(empID[1]);
                System.out.println(empID[2]);

                empID[0] = 10;
                empID[1] = 20;
                empID[2] = 30;

        }

}*/

/*class array{

        public static void main(String[] args){

               int  empID[] = new int[]{110,120,130};        //  we can also this method to declare array

                System.out.println(empID[0]);             // output : 110  120  130  10 20 30
                System.out.println(empID[1]);
                System.out.println(empID[2]);

                empID[0] = 10;
                empID[1] = 20;
                empID[2] = 30;

                System.out.println(empID[0]);
                System.out.println(empID[1]);
                System.out.println(empID[2]);

        }
}*/

/*import java.util.Scanner;
class array{

        public static void main(String[] args){

                Scanner sc = new Scanner(System.in);


             System.out.print("ENTER JERSEY NO FOR PLAYER 1");
             int jr1 = sc.nextInt();

             System.out.print("ENTER JERSEY NO FOR PLAYER 2");
             int jr2 = sc.nextInt();

             System.out.print("ENTER JERSEY NO FOR PLAYER 3");
             int jr3 = sc.nextInt();

             System.out.print("ENTER JERSEY NO FOR PLAYER 4");
             int jr4 = sc.nextInt();

             System.out.print("ENTER JERSEY NO FOR PLAYER 5");
             int jr5 = sc.nextInt();

        System.out.println("player 1 "+ jr1);
        System.out.println("player 2 "+ jr2);
        System.out.println("player 3 "+ jr3);
        System.out.println("player 4 "+ jr4);
        System.out.println("player 5 "+ jr5);


        }

}*/

/*import java.util.Scanner;
class array{

        public static void main(String[] args){
                Scanner sc = new Scanner(System.in);

                System.out.print("ENTER ARRAY SIZE : ");
                int size = sc.nextInt();

                int arr[] = new int[size];

                int sum = 0;
                for(int i = 0;i<arr.length;i++){
                        System.out.print("ENTER ELEMENT :");
                        arr[i] =  sc.nextInt();

                }
                for(int i=0;i<arr.length;i++){
                        System.out.println(arr[i]);
                        sum = sum+arr[i];
                        //System.out.println(sum);                             // this line must write outside of for loop because we need total sum.
                }
                        System.out.println(sum);

                // System.out.println("size of an array :" + arr.length);       // it prints number boxes & is equal to the size



        }

}*/

// 2-D ARRAY

/*class array{
    public static void main(String[] args){

        int arr[][] =new int[2][2];         //  2D array
        arr[0][0] = 10;
        arr[0][1] = 20;
        arr[1][0] = 30;
        arr[1][1] = 40;

        System.out.println(arr [1][1]);      // 40
        System.out.println(arr[0][1]);       // 20
  
        
  
    }
}
*/

// finding largest number in array

/*import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = new int[5];
  
        for(int i= 0;i<5;i++){
            System.out.println("Enter number:");
            arr[i] = sc.nextInt();
            
        }
        int x = Integer.MIN_VALUE;
         System.out.println(x);   
        for(int i =0;i<5;i++){
                if(x<arr[i]){
                        x = arr[i];
                }           
        }
        System.out.println(x);
        
    }
} */

/*import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = new int[5];
  
        for(int i= 0;i<5;i++){
            System.out.println("Enter number:");
            arr[i] = sc.nextInt();
            
        }
        int ismin = Integer.MAX_VALUE;
         System.out.println(ismax);
        for(int i =0;i<5;i++){
                if(ismax>arr[i]){
                        ismax = arr[i];
                }           
        }
        System.out.println(ismin);
        
    }
}*/

/*import java.util.Scanner;

class jagged {

        public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);

                int arr[][] = new int[3][];
                arr[0] = new int[2];
                arr[1] = new int[1];
                arr[2] = new int[3];

                for (int i = 0; i < arr.length; i++) {
                        for (int j = 0; j < arr[i].length; j++) {

                                arr[i][j] = sc.nextInt();
                        }
                }
                for (int i = 0; i < arr.length; i++) {
                        for (int j = 0; j < arr[i].length; j++) {

                                System.out.print(" "+arr[i][j]);
                        }
                        System.out.println();
                }

        }
}*/

/*import java.util.Scanner;
class jagged{
        public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);
                System.out.println("ENTER STRING :");
                String str1 =new String(sc.next());

                System.out.println("ENTER STRING :");
                String str2 =new String(sc.next());

                System.out.println(str1.contains(str2));
        }
}*/

class jagged {
        public static void main(String[] args) {

                String str1 = "ABCddE";
                String str2 = "";

                for (int i = 0; i < 6; i++) {
                        int current = (int) str1.charAt(i);
                        if (current >= 65 && current <= 90) {
                                str2 = str2+(char)(current+32);
                        }else{
                                str2 += str1.charAt(i);
                        }

                }
                System.out.println(str2);
        }
}