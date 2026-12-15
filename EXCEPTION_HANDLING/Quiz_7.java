import java.util.*;
class FailedExamException extends RunException{
    FailedExamException(String str){
        super(str);
    }
}
public class Quiz_7 {
    public static void main(String[] args) {
        
        int [] pass = new int[5];
        Scanner sc = new Scanner(System.in);
        for(int i =0;i<pass.length;i++){
            int marks = sc.nextInt();
            if(marks < 40){
                throw new FailedExamException("Rexam !!");
            }
        }
    }
}


// compile time errorfor constructor class FailedExamException should extends exception or RuntimeException