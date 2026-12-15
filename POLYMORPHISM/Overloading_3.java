class Client {
    
    int Fun(int x) {
        System.out.println("int-Fun");
        return 10;
    }

    float Fun(int y) {
        System.out.println("float-Fun");
        return 4.5f;
    }

    // compiler only checks method signature and should be different 

    // error: method Fun(int) is already defined in class Client
    // float Fun(int y) {
    //       ^
}
public class Overloading_3 {
    public static void main(String[] args) {
        
    }
}
