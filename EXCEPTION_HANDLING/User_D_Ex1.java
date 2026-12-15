public class User_D_Ex1 {
    public static void main(String[] args) {
        
        System.out.println("Start code");
        try{
            System.out.println(10/0);
        }finally{
            System.out.println("in finally");
        }
        System.out.println("End code");
    }
}

// Start code
// in finally
// Exception in thread "main" java.lang.ArithmeticException: / by zero
// at User_D_Ex1.main(User_D_Ex1.java:6)