
// Here instance varible and local variable of Pedri different  

class Pedri {

    int x = 10;
    int y = 20;

    Pedri(int a , int b) {
        System.out.println(x);  // 10
        System.out.println(y);  // 20

        x = a;
        y = b;
    }

    void PrintData() {
        System.out.println(x);  // 15
        System.out.println(y);  // 52
    }
}
public class this_Ref1 {
    public static void main(String[] args) {
        Pedri obj = new Pedri(15, 52);
        obj.PrintData();

    }
}
