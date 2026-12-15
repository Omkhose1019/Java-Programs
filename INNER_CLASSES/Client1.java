class Demo{

    void fun(){
        System.out.println("in fun Demo");
    }
}

public class Client1 {
    public static void main(String[] args) {
        Demo obj = new Demo(){
           
            void fun(){
                System.out.println("In fun Client$");
                run();
            }
            void run(){
                System.out.println("in run Client$");
            }

        };
        obj.fun();
        //obj.run();            // we can not call method which is only present in anonymous inner class
    }
}
