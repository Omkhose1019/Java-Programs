// important code for even methods have hidden this (keyword)

public class this_Ref3 {
    int x  = 10;

    void Barca() {
        System.out.println(this);
    }
    public static void main(String[] args) {
    
        this_Ref3 obj1 = new this_Ref3();
        this_Ref3 obj2 = new this_Ref3();

        obj1.Barca();               //   this_Ref3@251a69d7
        obj2.Barca();               //   this_Ref3@7344699f


    }
}
