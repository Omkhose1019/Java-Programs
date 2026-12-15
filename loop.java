// even number

/*class loop {
    public static void main(String[] args) {
         
        for(int i = 0;i <= 15;i++){
        System.out.println(i);
        i=i+1;
        }
            
        }
    }*/

// odd number

/*class loop {
    public static void main(String[] args) {
         
        for(int i = 1;i <= 15;i++){
        System.out.println(i);
        i=i+1;
        }
            
        }
    }*/
    

/*class loop{
    public static void main(String[] args) {

        int x = 29;
        for(int i = 1;i<=10;i++){           
             System.out.println(x * i);

        }
    }
}*/

// SUM OF NUMBERS 1 TO 20
/*class SumFrom1To20 {
    public static void main(String[] args) {
        int sum = 0;
        for (int i = 1; i <= 20; i++) {
            sum += i;
        }
        System.out.println(sum);
}
}*/














 /*class loop {
   public static void main(String[] args) {

    for(int i = 1; i<=5;i++){
          System.out.println("hello");
    }                                            // scope means {..body...}  ek scope 
                                                 // eka scope madhe same variable donada initialize nahi hot 
    int i = 1;
    while(i<=5){
        System.out.println("hello");
        i++;
    }

}    
}*/


/*class loop{
    public static void main(String[] args) {
        
    for(int i = 5; i<=25; i++){
        //i=i+1;
        System.out.println(i);
        i=i+1;
    }
}
}*/


// reverse order 27 to 13

/*class loop{
    public static void main(String[] args) {
        
    for(int i = 27; i>=13; i--){
       // i = i-1;
        System.out.println(i);
      // i = i-1;
    }
}
}*/


/*class loop{
    public static void main(String[] args) {
        
    for(int i = 1; i<=5; ){
                                           // 1 always smaller than 5 infinite 1 will printed
        System.out.println(i);             // condition false zlich nhi
    }
}
}*/

/*class loop{
    public static void main(String[] args) {
        
    for(int i = 1; i<=5; ){

        System.out.println(i++);      // output : 1 to 5
    
    }
  }
}*/



/*class loop{
    public static void main(String[] args) {
        
    for(int i = 1; i<=5; ){

        System.out.println(i);
        i--;                      // 1 o -1 -2 -3 -4 ........until -214 cr (range 0f int)
    }
  }
}*/



/*class loop{
    public static void main(String[] args) {
        
    for(byte i = 1; i<=5; ){          // 1 0 -1 -2 -3 -4...... until -128(range of byte)

        System.out.println(i);     
        i--;
    }
  }
}*/



/*class loop{
    public static void main(String[] args) {
    int  num = 5;
    for(int i = 1; i<=5; i++){
        num = num * i;
        System.out.println(num);      // output : 5 10 30 120 600
                                     // value 0f num is updating for loop round
    }
  }
}*/


// 7 table

/*class loop{ 
        public static void main(String[] args) {       
        
    for(int i = 7; i<=70; ){
        System.out.println(i);      // output : table of 7
    i=i+7;
    }
  }
}*/

/*class loop{ 
  public static void main(String[] args) {       
      int  num = 7;
      for(int i = 1; i<=10; i++){           // output : table of 7
        System.out.println(num * i);      
    }
  }
}*/

/*class loop{
     public static void main(String[] args) {
    
        for(int i = 1; i<=40;i++ ){
            if(i % 4==0 && i % 5 ==0){
                  break;
            }
            System.out.println(i);
        }
   }
}          */


// nested for loop     

/*class loop {
   public static void main(String[] args) {

    for(int i = 1;i <= 5;i++){
                                                    
            for(int a = 1;a <= 3;a++){
                System.out.print("* ");
            }
          System.out.println();
    }
  }
}       */
/*output :     * * *
               * * * 
               * * *     
               * * *    */


/*class loop{
     public static void main(String[] args) {
     
        int num = 1;
        for(int i = 1; i<=3;i++ ){

            for(int a = 1; a <= 3;a++){
                   System.out.print(num++ );
                
            }
            System.out.println();
            
 8/       }
   }
}

/* output:          123
                    456
                    789 */


/*class loop{
     public static void main(String[] args) {
     
        char ch = 65;                            // ASCII value taken
        for(int i = 1; i<=3;i++ ){

            for(int a = 1; a <= 3;a++){
                   System.out.print(ch++ +" ");            // for space + " "
            }
            System.out.println();
            
        }
   }
}         */
 
   /*   A B C 
        D E F
        G H I     */


/*class loop{
     public static void main(String[] args) {
     
        int num = 1;
        for(int i = 1; i<=3;i++ ){

            for(int a = 1; a <= 3;a++){
                   System.out.print(num++ +"  " );
                     num = num +1;
            }
            System.out.println();
            
        }
   }
}*/
  /*  output:       1  3  5  
                    7  9  11
                    13  15  17      */


/*class loop{
     public static void main(String[] args) {
     
        for(int i = 1; i<=3;i++ ){

            for(int a = 1; a <= 3;a++){
                   System.out.print(a +"  " );          //   1 2 3
                   //num = num +1;                      //   1 2 3
             }                                          //   1 2 3
            System.out.println();
        }
   }
}                    */


/*class loop{
     public static void main(String[] args) {
    
        for(int i = 1; i<=3;i++ ){
            char ch = 97;
            for(int a = 1; a <= 3;a++){
                   System.out.print(ch++ +"  " );
            }
            System.out.println();
        }
   }
}          */


/*class loop{
     public static void main(String[] args) {
    
        for(int i = 1; i<=3;i++ ){
            int ch = 97;
            for(int a = 1; a <= 3;a++){
                   System.out.print(ch++ +"  " );
            }
            System.out.println();
        }
   }
}          */
       /*97 98 99  
         97 98 99
         97 98 99 */






/*class loop{
     public static void main(String[] args) {
    
        for(int i = 1; i<=3;i++ ){
            int ch = 97;
            for(int a = 1; a <= 3;a++){
                   System.out.print((char)ch++ +"  " ); // here typecast charcter coverts int data type to character
                   
            }
            System.out.println();
        }
   }
} */
   /*   a b c 
         a b c 
         a b c */



/*class loop{
     public static void main(String[] args) {
    
        for(int i = 1; i<=3;i++ ){
            char ch = 'a';
            for(int a = 1; a <= 3;a++){
                   System.out.print((int)ch++ +"  " );   // 97 98 99
            }                                            // 97 98 99
            System.out.println();                        // 97 98 98
        }
   }
}          */



