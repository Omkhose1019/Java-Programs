// if-statements

/*class controlstatement{
     public static void main(String[] args) {

            int x = 57;
            int y = 57;

            if (x == y) {  // condition should be boolean only T or F ans 
            System.out.println("same value");
           }
     }
} */


/*class controlstatement{
     public static void main(String[] args) {
          
          int x = 2;                                                     // hardcoded value already defined not taken from user 
          
          System.out.println("start code");
          
          if (x<5) {

               System.out.println("statement 1");
               System.out.println("statement 2");   
          }
          System.out.println("end code");

     }
}*/


// if -else statement

/*class controlstatement{
    public static void main(String[] args) {
     
     int age = 17;

     if( age >= 18 ){

         System.out.println("eligible fo voting");
 }
     else{

     System.out.println("not eligible for voting");
}
     System.out.println("end code");     // not a part of control statement, will executed

}

}*/


// if-else if

 /*class controlstatement {
       public static void main(String[] args) {
    
          int marks = 78;

     if(marks>90){

          System.out.println("A GRADE");
     }
     else if(marks<80) {

          System.out.println("B GRADE");
     }
     else if(marks<70){

          System.out.println("C GRADE");
     }
     else{

          System.out.println("FAIL");
     }
}
 }*/


 // switch-case statement 

/*class controlstatement {
 
     public static void main(String[] args) {
          
            int num = 3;
            System.out.println("before switch");
            switch(num){
                 
               case 1 : 
                        System.out.println("one");         
               case 2 :
                        System.out.println("two");       // checks num==case number if equal then executed
               case 3 :
                        System.out.println("thee");          
            }
          
            System.out.println("after switch");        

     }
 }*/


 /*class controlstatement {
     public static void main(String[] args) {
          
            int num = 2;
            System.out.println("before switch");
            switch(num){
                 
               case 1 : 
                        System.out.println("one");    
               case 2 :
                        System.out.println("two");       
               case 3 :
                        System.out.println("thee");  
                        
               default :                                      // jar ek pn case condition T nhi zali tr default will exected
                        System.out.println("in default case");
            }
          
            System.out.println("after switch");        

     }
}*/
     // output : before switch
       /*        two                           // condition T zales fkt case & default (asel tar) condition check nhi karat body will execute 
                 three
                 in default case
                 after switch         */


/*  class controlstatement {
     public static void main(String[] args) {
          
            int num = 2;
            System.out.println("before switch");
           
            switch(num){        
                 
               case 1 : 
                        System.out.println("one");   
                        break; 
               case 2 :
                        System.out.println("two");
                        break;      
               case 3 :
                        System.out.println("thee");
                        break;          
               default : 
                        System.out.println("in default case");
           
                    }
          
            System.out.println("after switch");        

     }
 }                */
  // output : before switch
       /*     two         
              break lihales jith cond T pudhach kahich execute honar nahi / direct switch chya baher
              after switch*/



/*  class controlstatement {
     public static void main(String[] args) {
          
            float x = 1.5f;
            System.out.println("before switch");
           
            switch(x){                                 // switch madhe fkt integer,string & char value chalate    switch(1.5)..wrong
                 
               case 1.0 : 
                        System.out.println("one");   
                        break; 
               case 1.5:
                        System.out.println("two");
                        break;    
               case 2.0 :
                        System.out.println("thee");
                        break;                               // compile time error will happens
               default : 
                        System.out.println("in default case");
           
                    }
          
            System.out.println("after switch");        

     }
 }    */



 /*class controlstatement {
     public static void main(String[] args) {
          
            String friends = "om";
            System.out.println("before switch");
           
            switch("friends"){                                
                 
               case  "amit"  : 
                        System.out.println("amit");   
                        break; 
               case "om":
                        System.out.println("vijay");
                        break;    
               case  "vijay":
                        System.out.println("om");
                        break;                           
               default : 
                        System.out.println("in default case");
           
                    }
          
            System.out.println("after switch");        

     }
 }    
 
  output  : 
            before switch
            om
            after switch
  */


 /* class controlstatement {
     public static void main(String[] args) {
          
            int x = 25;
            System.out.println("before switch");
           
            switch(x){                                
                 
               case  10>5  : 
                        System.out.println("amit");   
                        break;                            // booleam value cannot write in case condi
               case 10==5:
                        System.out.println("vijay");
                        break;    
               case  25 :
                        System.out.println("om");
                        break;                           
               default : 
                        System.out.println("in default case");
           
                    }
          
            System.out.println("after switch");        

     }
 }    
 output : compile-time error*/

/*class controlstatement {
     public static void main(String[] args) {
          
            int x = 50;
            System.out.println("before switch");
           
            switch(x){                                
                 
               case  25+25: 
                        System.out.println("amit");   
                        break; 
               case 30+20:                                  // error
                        System.out.println("vijay");
                        break;    
               case  50:                                    // error
                        System.out.println("om");
                        break;                           
               default : 
                        System.out.println("in default case");
           
                    }
          
            System.out.println("after switch");        

     }
 }    */

 //output : 2 errors      duplicate values case

/*import java.util.Scanner;
class controlstatement{
     public static void main(String[] args) {
          Scanner sc = new Scanner(System.in);    

          System.out.println("ENTER FLOAT VALUE");
          float x = sc.nextFloat();

               if(x%6==0){
                    System.out.println("divisible by 6");
               }else{

                    System.out.println("not divisible by 6");
               }


     }

}*/

/*import java.util.*;
class controlstatement{
     public static void main(String[] args) {
          Scanner sc = new Scanner(System.in);    

          System.out.println("ENTER three numbers");
          int x = sc.nextInt();
          int y = sc.nextInt();
          int z = sc.nextInt();

          if(x*x + y*y == z*z){

               System.out.println("triplets");
          }else{
               System.out.println("not triplets");
          }

     }

} */



// EVEN OR ODD USING SWITCH - CASE



/*class controlstatement{
     public static void main(String[] args) {
          
          int x = 45;
          switch(x % 2 ){
                case 1 :
                System.out.println("number is odd"); 
                break;   
                case 0 : 
                System.out.println("number is even ");
               break;



          }
     }
}*/



/*class controlstatement{
     public static void main(String[] args) {

          int ch[] = new int[]{'a','b','c','d','e','f'};
          System.out.println(ch);
     }
}*/

/*class controlstatement{

     public static void main(String[] argss){

          for(int i = 0;i<=127;i++){

               System.out.println(i + " = " +(char)i);
          }
     }
} */


