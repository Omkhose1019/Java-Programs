// prints table of number

/*public class pattern3 {

    pattern3(){
        for(int i = 7;i<=70;){
            System.out.print(i+" ");
            i+=7;
        }
    }
    public static void main(String[] args) {
        int num = 7;
        for(int i = 1;i<=10;i++){
            System.out.print(i*num+" ");

        }
            System.out.println();
            pattern3 obj = new pattern3();

    }
}
*/
// by taking output by user

import java.util.Scanner;
public class pattern3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("enter no you want to prints its table :");
        int x = sc.nextInt();

        for(int i = 1;i<=10;i++){
            System.out.println(i*x+" ");
        }
    }
    
}
