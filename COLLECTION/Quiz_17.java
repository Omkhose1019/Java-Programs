import java.util.LinkedList;

public class Quiz_17 {
    public static void main(String[] args) {
        
        LinkedList<Quiz_17> LL  = new LinkedList<>();

        for(int i =0;i<5;i++){
            Quiz_17 obj = new Quiz_17();
            LL.add(obj);
        }

        for(Quiz_17 ob : LL){
            System.out.println(ob);
        }
    }
}

// if you want to print data instead of addresses refer next quiz
