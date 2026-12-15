
//import java.util.Scanner;

/*class input{
        public static void main(String[] args){

                Scanner sc = new Scanner(System.in);
                System.out.print("ENTER NAME");
                String name = sc.next();
        System.out.println(name);

        }


}*/


/*class input {
        public static void main(String[] args){
                Scanner sc = new Scanner(System.in);

                System.out.print("ENTER NAME : ");
                String  name = sc.next();

        System.out.print(" ENTER COLLEGE NAME :");
        String clgname = sc.next();

                System.out.print("ENTER STUDENT ID :");
                int Studid = sc.nextInt();

        System.out.print("ENTER CGPA :");
        float marks = sc.nextFloat();


                System.out.println(name);
                System.out.println(clgname);
                System.out.println(Studid);
                System.out.println( marks);

        }

}
*/
// by using scanner method
/*import java.util.Scanner;
class input{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("ENTER NUMBER :");
        int x = sc.nextInt();

        if( x % 2 == 0){
            System.out.println("number is even ");
        }else{
            System.out.println("number is odd");
        }

    }
}*/

// by using bufffered method

/*import java.io.*;
class input{
    public static void main(String[] args)throws IOException {        // Scanner is in util package 
        InputStreamReader isr = new InputStreamReader(System.in);     // & isr and br are in io package
        System.out.println("ENTER NUMBER :");
        BufferedReader br = new BufferedReader(isr);
        int x = Integer.parseInt (br.readLine());                     //for scanner sc. & for buffered br.
    
       if( x % 2 == 0){
            System.out.println("number is even ");
        }else{
            System.out.println("number is odd");
        }

    }
}*/

/*import java.util.Scanner;
class input{
        public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.print("ENTER NUMBER :");
        byte age = sc.nextByte();

        if( age >= 18){
           System.out.println("you are eligible for voting");
       }else{
           System.out.println("you are not eligible for voting");
           }
     }
}*/

/*  import java.io.*;

class input{
        public static void main(String[] args)throws IOException{
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr);

        System.out.print("ENTER NUMBER :");
        int age = Integer.parseInt(br.readLine());

        if( age >= 18){
           System.out.println("you are eligible for voting");
       }else{
           System.out.println("you are not eligible for voting");
           }
     }
} */


/*import java.io.*;

class input{
        public static void main(String[] args)throws IOException{
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr);

        System.out.print("ENTER NUMBER :");
        int x = Integer.parseInt(br.readLine());

        if( x % 8 ==0){
           System.out.println("number is divisible by 8");
       }else{
           System.out.println("number is not divisible by 8");
           }
     }
}*/


/* import java.util.Scanner;

class input{
        public static void main(String[] args){

                Scanner sc = new Scanner(System.in);
                System.out.print("ENTER NUMBER :");   // write every syntax properly
                int x = sc.nextInt();
                
        for(int a = 1; a<=10 ;a++ ){
        System.out.println(x * a);
        }
    }
}*/


/*import java.util.Scanner;

class input{
        public static void main(String[] args){

                Scanner sc = new Scanner(System.in);
                System.out.print("ENTER FIRST NUMBER :");
                int num1 = sc.nextInt();
        
                 System.out.print("ENTER SECOND NUMBER :");
                 int num2 = sc.nextInt();

                
            if(num1<=num2){
             for(int i =num1; i<=num2;i++){
                System.out.print(i);
             }
            }
             else{
            for(int i = num2; i<= num1 ;i++){
                System.out.println(i);
            }

             }
               
        }
}*/


/*import java.io.*;
class input{
    public static void main(String[] args)throws IOException {
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader (isr);
        System.out.print("ENTER NUMBER");
        int x =Integer.parseInt(br.readLine());

        for(int i = 10 ; i>=1; i--){
            System.out.println(x * i);
        }
    }
}*/

// WAP to take the range as input from user & print sum of numbers in the range

/*import java.util.*;
class input{
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);

        System.out.println("ENTER FIRST NUMBER");
        int num1 = sc.nextInt();

        System.out.println("ENTER SECOND NUMBER");
        int num2 = sc.nextInt();                      
                                                    // this program is for 
        int sum =0;                                 // if num1 is 23 & num2 is 30..... 23+24+25+26+27+28+29+30
        if(num1<num2){                              // even num1 and num2 is taken in addition
        for(int i =num1;i<=num2;i++){
            sum = sum + i;
        }
            System.out.println(sum);
    }else{
        for(int i =num2;i<=num1;i++){
            sum = sum + i;
        }
            System.out.println(sum);
    }
}        
}*/

    
/*import java.util.*;
class input{
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);

        System.out.println("ENTER FIRST NUMBER");
        int num1 = sc.nextInt();

        System.out.println("ENTER SECOND NUMBER");
        int num2 = sc.nextInt();                      
                                                    // this program is for 
        int sum =0;                                 // if num1 is 23 & num2 is 30..... 24+25+26+27+28+29=
        if(num1<num2){                              // num1 and num2 is not in addition
        for(int i =num1;i<num2;i++){
            sum = sum + (i+1);
        }
            System.out.println(sum);
    }else{
        for(int i =num2;i<num1;i++){
            sum = sum + (i+1);
        }
            System.out.println(sum);
    }
}        
}*/


// WAP to take the rangr from the user and print the even numbers

/*import java.util.*;
class input{
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);

        System.out.println("ENTER FIRST NUMBER");
        int num1 = sc.nextInt();

        System.out.println("ENTER SECOND NUMBER");
        int num2 = sc.nextInt();                     
        
        if(num1<num2){
        for(int i = num1 ; i<=num2; i++){      // if condition inside for loop because we need even numbers
         if(i % 2 ==0){
            System.out.println(i);
         }
        }
    }else{
        for(int i =num2 ; i<=num1 ; i++){
           if(i % 2 == 0){
            System.out.println(i);
           }
        }
    }
     }
} */       

//take marks in 4 subject from user and calculate its %

/*import java.util.*;
class input{
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);

        System.out.println("MARATHI :");
        int a = sc.nextInt();

        System.out.println("ENGLISH :");
        int b = sc.nextInt();        


        System.out.println("MATHS :");
        int c = sc.nextInt();        


        System.out.println("SCIENCE :");
        int d = sc.nextInt();        

        int totalmarks = 400;
        int makrs = a+b+c+d;
        int percent = (a+b+c+d)/4;
       System.out.println(percent+"%");

    }
}*/


// take a input from user and print it is vowel or not
/*import java.util.*;
class input{
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        System.out.print("ENTER CHARACTER :");
        char ch =sc.next().charAt(0);

      if(ch =='a' || ch == 'e' || ch == 'i' || ch == '0' || ch == 'u'
       ||  ch =='A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U'){

        System.out.println("IS A VOWEL");
      }
      else{

        System.out.println("IS NOT A VOWEL");
      }

    }
}*/



// THERE ARE 5 ROOMS A B C D WE HAVE TO PRINT STUDENTS IN THIS ROOMS TAKING ROOMS NUMBER FROM USER..

/*import java.util.Scanner;
class input{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("ENTER ROOM NUMBER :" );
        char ch = sc.next().charAt(0);
                                                                             // WRITE ANY CHARACTER IN SINGLE QUOTE ALWAYS                   
        if(ch == 'A'){                                                       // HERE WE CAN NOT WRITE ELSE COND BECAUSE ROOM NUBERS ARE SPECIFIED AS (A B C D E)
            System.out.println("ONKAR SUTAR\nOM KHOSE\nSHIVAM TARDE");      // JARI ROOM NUMBER NASALA TARI ELSE BLOCK WILL EXECUTED FOR ( F TO Z ANY CHARCTER) CODE WILL RUN
        }
        else if (ch == 'B') {
            System.out.println("SURAJ PAWAR\nPANKAJ KARALE\nRAM");
        }else if (ch == 'C') {
            System.out.println("AMIT PATADE\nSHAM SUNDAR ");    
        }else if (ch == 'D') {
            System.out.println("VIJAY PARIHAR\nADITYA GARAD\nGOPAL BIRAJDAR");
        }else if (ch == 'E') {
            System.out.println("GANESH PAWAR\nADITYA KADAM\nSHREE HAWALE");
        }

   }

}*/


// try using for loop


/*import java.util.Scanner;
class input{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("ENTER ROOM NUMBER :");
        char any = sc.next.charAt(0);

        for (char ch = any ; ch <= E ; ch++){
            System.out.println("");

        }


    }
}*/