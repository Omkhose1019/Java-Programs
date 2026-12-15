class Demo{
    void run(){
        System.out.println("in run-Demo");
    }
}

public class Client2 {
    public static void main(String[] args) {
        
        new Demo(){
            void run(){
                System.out.println("in run-Client2$");
            }
        }.run();
 
    }
    
}
