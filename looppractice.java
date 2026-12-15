
// question: print 123456789

/*class looppractice {
    public static void main(String[] args) {
        for(int i =1 ; i < 10;i++){
            System.out.print(i);
        }
    }
}*/

/*  class looppractice {
      public static void main(String[] args) {
           int i =1 ;
           while(i<=9){
           System.out.print(i);   
           i++;     
           }
 }
}*/

/*    1 1 1 
      1 1 1 
      1 1 1         */
/*class looppractice{
    public static void main(String[] args) {
        int num =1;
        for (int i = 1;i<=3; i++){
            for(int a=1; a<=3;a++){
                System.out.print(num);
            }
        System.out.println();
        }
    }
}*/
/*    1 2 3
      1 2 3
      1 2 3 */
 
/*class looppractice{
    public static void main(String[] args) {
        for (int i = 1;i<=3; i++){
            for(int a=1; a<=3;a++){
                System.out.print(a +" ");
            }
        System.out.println();
        }
    }
}*/

/*123
  456
  789*/

/*class looppractice{
    public static void main(String[] args) {
        int num =1;
        for (int i = 1;i<=3; i++){
            for(int a=1; a<=3;a++){
                System.out.print(num++ +"  ");
            }
        System.out.println();
        }
    }
}*/
/*1  3  5
  7  9  11
  13  17  19
 */
/*class looppractice{
    public static void main(String[] args) {
        int num =1;
        for (int i = 1;i<=3; i++){
            for(int a=1; a<=3;a++){
                System.out.print(num +"  ");
                num = num+2;
            }
        System.out.println();
        }
    }
}*/

/*0 2 4 
  6 8 10
  12 12 14 */

/*class looppractice{
    public static void main(String[] args) {
        int num =0;
        for (int i = 1;i<=3; i++){
            for(int a=1; a<=3;a++){
                System.out.print(num +"  ");
                num = num+2;
            }
        System.out.println();
        }
    }
}*/

//A  B  C  
//D  E  F
//G  H  I

/*class looppractice{
    public static void main(String[] args) {
        char ch = 65;                              // s
        for (int i = 1;i<=3; i++){
            for(int a=1; a<=3;a++){
                System.out.print(ch+++"  ");
            }
        System.out.println();
        }
    }
}*/

//  1  2  3  
//  A  B  C
//  4  5  6
//  D  E  F

/*class looppractice{
    public static void main(String[] args) {
        int x = 1;
        char ch =65;
        for (int i = 1;i<=4; i++){
            for(int a=1; a<=3;a++){

                if (i % 2!=0) {
                    System.out.print(x++ +"  ");
                } else  { 
                     System.out.print(ch++ +"  ");
                 }
            } 
        System.out.println();
        }
    }
}*/

//  A  B  C  D  
//  a  b  c  d
//  E  F  G  H
//  e  f  g  h


/*class looppractice{
    public static void main(String[] args) {
        char x = 97;
        char ch =65;
        for (int i = 1;i<=4; i++){
            for(int a=1; a<=4;a++){

                if (i % 2!=0) {
                    System.out.print(ch++ +"  ");
                } else  { 
                     System.out.print(x++ +"  ");
                 }
            } 
        System.out.println();
        }
    }
}*/

   //  1 4 9
   //  16 25 36  
   //  49  64  81


/*class looppractice{
    public static void main(String[] args) {
        int x = 1;
        for (int i = 1;i<=3; i++){
            for(int a=1; a<=3;a++){
                System.out.print(x * x +"  ");
               x = x + 1;
            } 
        System.out.println();
        }
    }
}*/

/*  1234
 *  4321
 *  1234
    4321 */



/*class looppractice{

        public static void main(String[] args){

        int x = 1 ;
        int y = 4 ;
        int k = 1 ;
        int l = 4;
        for (int i = 1; i<=4;i++){
                for(int a = 1; a<=4; a++){

                    if(i == 1){
                       System.out.print(x++ + "  ");
                    }
                   else if(i==2){
                       System.out.print(y-- + "  ");
                   }
                   else if(i==3){
                        System.out.print(k++ + "  ");
                   }
                    else{
                          System.out.print(l-- + "  ");

                   }

                    }
                        System.out.println();
    }
  }
}*/


/*class looppractice {

    public static void main(String[] args) {
        
       for (char ch =90;ch>=65;ch--){
            System.out.println(ch);

       }
    }    

} */



/*class looppractice {

    public static void main(String[] args) {
        
       for (int i =50;i>=10;i--){
        if( i% 5 == 0 ){
            System.out.println(i);
        }

       }
    }    

}*/



/*class looppractice {

    public static void main(String[] args) {
        
       for (int i =50;i<=100;i++){
        if( i % 4 == 0 && i % 5 == 0 ){
            System.out.println(i);
        }

       }
    }    

}*/


/*class looppractice {

    public static void main(String[] args) {
        
       for (int i =50;i<=100;i++){
        if( i % 4 == 0 && i % 5 == 0 ){
            System.out.println(i);
            break;
        }

       }
    }    

}*/


/*class looppractice {

    public static void main(String[] args) {
        
       for (int i =10;i>=1;i--){

            System.out.println(i*i);
            
        }

       }
    }    */


/*class looppractice {

    public static void main(String[] args) {
        
       for (int i =7;i>=1;i--){
            System.out.println(i  + "days remaining");
            
        }

       }
    }  */   



/*class looppractice {
    public static void main(String[] args) {
        
       for (char ch = 65 ;ch<=90;ch++){
        if(ch == 65){
            continue;
        }
        else if(ch == 69){
            continue;
        }
        else if( ch == 69){
            continue;
        }
        else if(ch == 73){
            continue;
        }
        else if(ch == 79){
            continue;
        }
        else if(ch == 85){
            continue;
        }
        System.out.println(ch);
        }

       }
    }  */

// EASY METHOD TO PRINTS ALPHBETS EITHOUT VOWELS


/*class looppractice{
    public static void main(String[] args) {
        
        for(char ch = 65;ch<=90;ch++ ){
            if(ch == 65 ||ch == 69 ||ch == 73 ||ch == 79 ||ch == 83 ){
            continue;                     // The continue statement immediately skips the rest of the loop body for the current iteration .
            }                             //— including anything after the if block (even if it's outside the if block).
            System.out.println(ch);
        
        }
    }
}*/


/*class looppractice{
    public static void main(String[] args) {
        
        int sum =0;
        for (int i = 90;i>=11;i--){
            sum = sum +i;
        }
        System.out.println(sum);
    }
}*/


/*class looppractice{
    public static void main(String[] args) {
        
        int sum =0;
        for (int i = 101;i<150;i++){
            sum = sum +i;
            i = i+1;
        }
        System.out.println(sum);
    }
}*/





































































































































// print 1 4 3 16 5 36 7 64 9     oberse here odd and even numbers are altenate & square 0f even numbers 
                                  // odd,even thought about % remainder
/*class looppractice{
     public static void main(String[] args) {
        int odd =1;
        int even = 2;
          for(int i = 0; i<9;i++ ){                   // dry run in notebook (HARD)
             if(i % 2==0){
               System.out.print(odd +" ");
               odd = odd + 2;
            }
            else{
               System.out.print(even * even +" ");
               even = even + 2;
            }
        }
   }
}          */


// 1 8 9 64 25 216   