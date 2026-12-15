interface Demo {

    void m1();

    void m2();

}

class DemoChild implements Demo {

    public void m1() {
        System.out.println("IN m1-Method");
    }

    public void m2() {
        System.out.println("IN m2-Method");
    }

    void m3() {

    }
}

public class MainWala5 {
    public static void main(String[] args) {

        Demo obj = new DemoChild();
        obj.m1();
        obj.m2();
        
        // obj.m3();
        // reference of parent then we can call only these methods which is present in
        // parent class
    }
}
