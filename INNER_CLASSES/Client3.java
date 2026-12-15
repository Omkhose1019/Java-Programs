// Parameterized anonymous inner class OR 
// inner class with method arguments 

class Parent {


}

class Child extends Parent {


}

public class Client3 {

    void fun(Object x) {

        System.out.println("in fun ");
        System.out.println(x);
    }

    public static void main(String[] args) {
        Client3 obj = new Client3();

        obj.fun(new Integer(10)); // this line same as ( Object x = new Integer(10) ) wrapper class
        obj.fun(10);

        obj.fun("OM KHOSE");
        obj.fun(new String("OM KHOSE")); // this line same as ( Object str = new String("OM KHOSE") )

        obj.fun(new Demo());
    }
}
