
class Parent{

    Parent() {
        System.out.println("Parent constructor");
    }
}

class Child extends Parent {

    int x = 10;
    static int y = 20;

    Child(){
        System.out.println("Child constructor ");
    }

    void fun() {

        System.out.println("in fun-child");
    }
}

public class Client5 {

    public static void main(String[] args){

        Child obj= new Child(){

            void fun() {
                System.out.println("In fun-anonymous");
                //System.out.println(x);
            }
        };

        obj.fun();

    }
}



//  IN CONSTRUCTOR FIRST LINE WILL ALWAYS SUPER()
