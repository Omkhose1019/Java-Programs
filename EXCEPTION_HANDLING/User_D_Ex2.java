public class User_D_Ex2 {
    public static void main(String[] args){

        System.out.println("Start code");
        try{
            System.out.println(10/0);
        }catch(ArithmeticException ae){
            System.out.println("In Catch Block");
        }finally{
            System.out.println("in finally");
        }
        System.out.println("End code");
    }   
}


//  Start code
//  In Catch Block
//  in finally
//  End code