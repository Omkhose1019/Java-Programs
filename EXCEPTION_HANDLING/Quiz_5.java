import java.util.*;
class HighFeverException extends RuntimeException{
    HighFeverException(String temp){
        super(temp);
    }
}
public class Quiz_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float temp = sc.nextFloat();
        if(temp >= 100)
            throw new HighFeverException("Immediatly visit to hospital");
    }
}
