public class F_Handling5 {
    F_Handling5()throws Exception {
        System.out.println("constructor");
    }
    F_Handling5(int x) {
        System.out.println("IN INT-CONSTRUCTOR");
    }
    public static void main(String[] args) {
        
        F_Handling5 obj = new F_Handling5(78);
        F_Handling5 obj2 = new F_Handling5();

    }
}
