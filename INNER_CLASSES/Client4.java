// Parameterized anonymous inner class OR 
// inner class with method arguments 

class Parent {


}

class Child extends Parent {


}

public class Client4 {

    void fun(Child obj) {

        System.out.println("in fun ");
    }

    public static void main(String[] args) {
        Client3 obj = new Client3();

        obj.fun();
        
    }
}
