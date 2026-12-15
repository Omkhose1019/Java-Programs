class Deo{
    private Deo() {
        System.out.println("IN PRIVATE DEO CONSTR");
    }
}
public class C_O_22 {
    private C_O_22(){
        System.out.println("IN private C_O_22 constr");
    }
    public static void main(String[] args) {
        C_O_22 obj = new C_O_22();

       // Demo obj1 = new Deo();
        // can not make object of Deo class Because 
        // its constructor is private

    }
}

// we cant see the constructor in byte code because constructor is private 

//  public class C_O_22 {
//    public static void main(java.lang.String[]);
//      Code:
//           0: new           #21                 // class C_O_22
//           3: dup
//           4: invokespecial #23                 // Method "<init>":()V
//           7: astore_1
//           7: astore_1
//           7: astore_1
//           8: return
//           7: astore_1
//           8: return
//  }
