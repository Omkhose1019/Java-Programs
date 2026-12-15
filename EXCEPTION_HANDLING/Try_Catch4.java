import java.io.*;
public class Try_Catch4 {
    public static void main(String[] args)throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Enter Your Age :");

        int age = 0;

        try{
            age = Integer.parseInt(br.readLine());
            Thread.sleep(5000);
        }catch(IOException e) {
            System.out.println("Connection Break ");
        }catch(NumberFormatException e){
            System.out.println("Wrong Format");
        }catch(InterruptedException io){
            System.out.println("zopu de re");
        }
        System.out.println("End Main ");
    }
}
