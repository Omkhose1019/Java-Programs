// in previous code InputmismatchException can happen when user will give incorrect value (like string)

import java.util.*;
public class Try_Catch2 {
    public static void main(String[] args) {
        
        int x =0;
        int y= 0;

        Scanner sc = new Scanner(System.in);
        try {

            x = sc.nextInt();
            y = sc.nextInt(); 
          
            // int x = sc.nextInt();
            // int y = sc.nextInt();        
            // these x & y have limited scope int his try catch they can't see int below try catch

        } catch (Exception e) {
            System.out.println("input mismatch");
        }
        try{
            System.out.println(x/y);
        }catch(Exception e){
            System.out.println("Zero Division Error");
        }
        System.out.println("END MAIN ");
    }
}
