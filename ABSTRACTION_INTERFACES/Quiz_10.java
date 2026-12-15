abstract class Demo{
    
    abstract void Fun();
    int num;
    float fnum;

}
public class Quiz_10 extends Demo{
    public static void main(String[] args) {
        
        num = 100;
        fnum = 1000;
        System.out.println(num);
        System.out.println(fnum);
    }
}


// corrected code 

/*abstract class Demo {
    abstract void Fun();   // abstract method
    int num;
    float fnum;
}

public class Quiz_10 extends Demo {
    // Abstract method implement करणे गरजेचे
    void Fun() {
        System.out.println("Inside Fun()");
    }

    public static void main(String[] args) {
        Quiz_10 obj = new Quiz_10();   // object तयार केला

        obj.num = 100;                 // instance variables set केले
        obj.fnum = 1000;

        System.out.println(obj.num);   // output: 100
        System.out.println(obj.fnum);  // output: 1000
        obj.Fun();                     // output: Inside Fun()
    }
}
*/