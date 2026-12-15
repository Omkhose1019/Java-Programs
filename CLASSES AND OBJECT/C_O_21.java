public class C_O_21 {
    
    // we can define static variables or methods only here Inside the class And Outside the methods

    static int x = 10;
    int y = 10;

    void Fun() {
    static int x = 10;          // error
        System.out.println(x);
    }

    public static void main(String[] args) {
        
        System.out.println(x);
        
    }
}
