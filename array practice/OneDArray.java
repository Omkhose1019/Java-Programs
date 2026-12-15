/*import java.util.Scanner;
public class OneDArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("ENTER SIZE OF AN ARRAY :");
        int arr[] = new int[sc.nextInt()];

        for(int i = 0; i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        for(int i = 0; i<arr.length;i++){
            System.out.println(" "+arr[i]);
        }
        for(int i = 0; i<arr.length;i++){
            if(i % 2 != 0){
                System.out.print(" "+arr[i]);
            }
        }
    }
}*/

/*import java.util.Scanner;
public class OneDArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("ENTER SIZE OF AN ARRAY :");
        int arr[] = new int[sc.nextInt()];

        for(int i = 0; i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        for(int i = 0; i<arr.length;i++){
            System.out.println(" "+arr[i]);
        }
        int sum = 0;
        for(int i = 0; i<arr.length;i++){
            if(arr[i] %2 != 0){
            System.out.println(arr[i]+" ");
            sum = sum +arr[i];    
        }
        }
        System.out.println("SUM OF ODD ELEMENTS :"+sum);
    }
}*/

/*import java.util.Scanner;
public class OneDArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("ENTER SIZE OF AN ARRAY :");
        int arr[] = new int[sc.nextInt()];

        for(int i = 0; i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        for(int i = 0; i<arr.length;i++){
            System.out.print(" "+arr[i]);
        }
        System.out.println();

        int count = 0;
        for(int i = 0; i<arr.length;i++){
            if(arr[i] %2 != 0){
                count = count +1;           // for loop madhi kadhi total nahi lihaychi
        }
        }
        System.out.println("NUMBER OF EVEN ELEMENTS :"+ count);
    }
}*/

/*import java.util.Scanner;
class OneDArray{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("ENTER SIZE OF AN ARRAY :");
        char arr[] = new char[sc.nextInt()];            // here we have to give size of an array and it is always integer value not char

        for(int i = 0;i<arr.length;i++){
            arr[i] = sc.next().charAt(0);
        }
        for(int i = 0;i<arr.length;i++){
            System.out.print(arr[i]);
        }
        System.out.println();

        for(int i =0;i<arr.length;i++){
            if(arr[i]=='A'||arr[i]=='E'||arr[i]=='I'||arr[i]=='O'||arr[i]=='U'||arr[i]=='a'||arr[i]=='e'||arr[i]=='o'||arr[i]=='u'){
                System.out.println("VOWEL IS PRESENT AT :"+ i);
            }
        }

    }
}*/

/*import java.util.Scanner;
class OneDArray{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("ENTER SIZE OF AN ARRAY :");
        int arr[] = new int[sc.nextInt()];            

        for(int i = 0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        for(int i = 0;i<arr.length;i++){
            System.out.print(arr[i]);
        }
        System.out.println();

        for(int i =0;i<arr.length;i++){
            if(arr[i]=='A'||arr[i]=='E'||arr[i]=='I'||arr[i]=='O'||arr[i]=='U'||arr[i]=='a'||arr[i]=='e'||arr[i]=='o'||arr[i]=='u'){
                System.out.println("VOWEL IS PRESENT AT :"+ i +"INDEX");    //  character internally integer madhe store hotay (ASCII)
            }
        }

    }
}*/

/*class OneDArray{
    public static void main(String[] args){

        int arr[] = new int[]{65,67,99};

        System.out.println(arr[0]);
         System.out.println(arr[1]);
          System.out.println(arr[2]);
    }
}*/

/*class OneDArray{
    public static void main(String[] args){

        int arr[] = new int[]{'A','c','d'};

        System.out.println(arr[0]);             // AsCII value of A c d will print
         System.out.println(arr[1]);
          System.out.println(arr[2]);
    }
}*/

/*class OneDArray{
    public static void main(String[] args){

        char arr[] = new char[]{65,67,99};
                                                // respective characters of ASCII value will print
        System.out.println(arr[0]);
         System.out.println(arr[1]);
          System.out.println(arr[2]);
    }
}*/

// FINDING ELEMENT'S INDEX BY ENTERING ELMENT FROM ARRAY
/*import java.util.Scanner;
public class OneDArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("ENTER SIZE OF AN ARRAY :");
        int arr[] = new int[sc.nextInt()];

        for(int i = 0; i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        for(int i = 0; i<arr.length;i++){
            System.out.print(" "+arr[i]);
        }
        System.out.println();
        System.out.println("ENTER ELEMENT TO FIND ITS INDEX :");
        int x = sc.nextInt();

        for(int i = 0; i<arr.length;i++){
            if( x == arr[i]){
                System.out.println("ELEMENT IS FOUND AT INDEX :"+i);
            }
        }
        
    }
}*/

/*import java.util.Scanner;
public class OneDArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("ENTER SIZE OF AN ARRAY :");
        int arr[] = new int[sc.nextInt()];

        for(int i = 0; i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        for(int i = 0; i<arr.length;i++){
            System.out.print(" "+arr[i]);
        }
        System.out.println();

        int product = 1;
        for(int i = 0;i<arr.length;i++){
            if(i %2 != 0){
                product = product * arr[i];
            }
        }
        System.out.println(product);
    
    }
}*/

/*import java.util.Scanner;
public class OneDArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("ENTER SIZE OF AN ARRAY :");
        int arr_size = sc.nextInt();

        int arr[] = new int[arr_size];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < arr.length; i++) {
            if (arr_size % 2 == 0) {
                System.out.print(" " + arr[i]);
                i = i + 1;
            } else {
                System.out.print(arr[i]);
            }

        }
    }
}*/

/*import java.util.Scanner;
public class OneDArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("ENTER SIZE OF AN ARRAY :");
        int arr_size = sc.nextInt();

        int arr[] = new int[arr_size];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < arr.length; i++) {
            if(arr[i] >= 5 && arr[i]<=9){
                System.out.print(" "+arr[i]);
            }
        }
    }
}*/

/*import java.util.Scanner;
public class OneDArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("ENTER SIZE OF AN ARRAY :");
        int arr_size = sc.nextInt();

        int arr[] = new int[arr_size];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        int x = Integer.MAX_VALUE;
        System.out.println(Integer.MAX_VALUE);
        for (int i = 0; i < arr.length; i++) {
            if(x>arr[i]){
                x = arr[i];
            }
        }
        System.out.println(x);
    }
}*/

/*import java.util.Scanner;
public class OneDArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("ENTER SIZE OF AN ARRAY :");
        int arr_size = sc.nextInt();

        int arr[] = new int[arr_size];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        int x = Integer.MIN_VALUE;
        System.out.println(Integer.MIN_VALUE);
        for (int i = 0; i < arr.length; i++) {
            if(x<arr[i]){
                x = arr[i];
            }
        }
        System.out.println(x);
    }
}*/
/* 

class OneDArray{
    public static void main(String[] args) {
        int arr[]={10,20,30,40,50,60};
        for(int i = 0;i<arr.length;i++){
            arr[i]=arr[i]+15;
            System.out.println(arr[i]);
        }
    }
}


class pdd{
void main(){
System.err.println();
System.out.println();
}
}*/

/*class OneDArray {

        static int x = 10;

        static {

                System.out.println("STATIC BLOCK 1");
        }
        static {

                System.out.println("STATIC BLOCK 2");
        }
        static {

                System.out.println("STATIC BLOCK 3");
        }
        static void run() {

                System.out.println("IN RUN METHOD ");
        }

        public static void main(String[] args){

               System.out.println("IN MAIN");
                run();
       }
}*/

/*class Outer {

    static void fun() {

        System.out.println("IN FUN");

        class Inner {
            int x = 10;

            Inner(int x) {

                System.out.println("INNER CONSTRUCTOR");
                System.out.println(x);
                System.out.println(this.x);
            }

            void fun() {
                System.out.println("IN INNER-FUN");
                class Inner2 {

                    Inner2() {

                        System.out.println("INNER2 CONSTRUCTOR");
                    }
                }
            }
        }

        Inner obj = new Inner(20);
        obj.fun();
    }

    public static void main(String[] args) {

        // Outer obj = new Outer();
        // obj.fun(); when we call through obj this$0 comes as parameter

        Outer.fun(); // when we call through class name this$0 is not present (methid should be
                     // static)

    }
}*/



class OneDArray{

    public static void main(String[] args) {
        
        int x = 10;
        int y = x+10;
    System.out.println(y);
    }

}