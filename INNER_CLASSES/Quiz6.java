class Outer {
    void Fun() {
        System.out.println("In Fun-Outer");
    }
}
public class Quiz6 {
    public static void main(String[] args) {
        
        Outer obj = new Outer(){void Fun() 
        {System.out.println("In FUn-Inner");}};
        obj.Fun();
    }
}
