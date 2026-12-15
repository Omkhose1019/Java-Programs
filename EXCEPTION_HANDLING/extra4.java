import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class extra4 {
    public static void main(String[] args) {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int x;
        int y;
        try{

            x = Integer.parseInt(br.readLine());
            y = Integer.parseInt(br.readLine());
            Thread.sleep(3000);
            System.out.println(10/0);

        }catch(IOException ie){
            System.out.println("IOex block");
        }catch(NumberFormatException ne){
            System.out.println("numberformat block");
        }catch(ArithmeticException ae){
            System.out.println("ArithmeticException block");
        }catch(InterruptedException ie){
            System.out.println("interrupted block");
        }
    }
}
