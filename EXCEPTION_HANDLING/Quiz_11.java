class TestDemo extends Exception{

}
public class Quiz_11 {
    public static void main(String[] args) {
        try{
            throw new TestDemo();
        }catch(TestDemo t) {
            System.out.println("caught");
        }
        System.out.println("catch");
        finally{
            System.out.println("Inside the finally block");
        }
    }
}
        //     try { ... }
        //     catch(...) { ... }        -> correct syntax
        //     finally { ... }

        // finally must directly follow try or catch.
        // You cannot insert statements (System.out.println("catch");) between catch and finally.
        