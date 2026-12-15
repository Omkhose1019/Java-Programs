import java.util.HashSet;
import java.util.Set;
class User {
    String Fname;
    String Lname;

    User(String Fname,String Lname){
        this.Fname = Fname;
        this.Lname = Lname;
    }

    public String toString() {

        return Fname + " " + Lname;
    }
}
public class Quiz_30 {
    public static void main(String[] args) {
        
        Set s = new HashSet<>();

        s.add(new User("Elon","Musk"));
        s.add(new User("Tim","Cook"));
        s.add(new User("Sundar","Pichai"));
        s.add(new User("Satya","Nadella"));

        for(var data : s){
            System.out.println(data);
        }
        
    }
}
