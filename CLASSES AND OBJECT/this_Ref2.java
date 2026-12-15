
// Here instance varible and local variable of Pedri same   

class Pedri {

    int x = 10;
    int y = 20;

    Pedri(int x , int y) {
        System.out.println(x);  // 10
        System.out.println(y);  // 20

        x = x;          // this is like 15 = 15;
        y = y;          // this is like 52 = 52;

        // correct way
        this.x = x;
        this.y = y;

    }

    void PrintData() {
        System.out.println(x);  
        System.out.println(y);  
    }
}
public class this_Ref2 {
    public static void main(String[] args) {
        Pedri obj = new Pedri(15, 52);
        obj.PrintData();

    }
}
