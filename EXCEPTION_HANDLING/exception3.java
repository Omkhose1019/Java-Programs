// default ecxception handler 

public class exception3 {
    static void gun(int x,int y) {
        System.out.println("Start Gun");
        System.out.println(x/y);
        System.out.println("End Gun");
    }
    static void fun(int x,int y){
        System.out.println("Start fun");
        gun(x,y);
        System.out.println("End Fun");
    }
    public static void main(String[] args) {
        
        int x = 10;
        int y = 0;

        System.out.println("Start Main ");
        fun(x,y);
        System.out.println("End Main ");
    }
}

// Start Main 
// Start fun
// Start Gun
// Exception in thread "main" java.lang.ArithmeticException: / by zero

