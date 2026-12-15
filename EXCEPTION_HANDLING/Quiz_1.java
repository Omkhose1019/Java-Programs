import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Quiz_1 {
    static void greet() {
        System.out.println("Hello Coders !!");
    }
    public static void main(String[] args) {
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int num = -1;
        greet();
        try{
            num = Integer.parseInt(br.readLine());
            System.out.println(10/num);
        }catch(IOException | ArithmeticException ae){
            System.out.println("Exception caught");
            ae.printStackTrace();
        }
    }
}
