import java.io.*;

public class Try_Catch3 {
    public static void main(String[] args)throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Enter Your Age :");

        int age = 0;

        try{
            age = Integer.parseInt(br.readLine());
        }catch(IOException e) {
            System.out.println("Connection Break ");
        }catch(NumberFormatException e){
            System.out.println("Wrong Format");
        }

        System.out.println("End Main ");
    }
}
