import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;
class User {
    private String Fname;
    private String Lname;

    User(String Fname,String Lname){
        this.Fname = Fname;
        this.Lname = Lname;
    }

    public String toString() {

        return Fname + " " + Lname;
    }
}
public class Quiz_37 {
    public static void main(String[] args) {
        
        LinkedList s = new LinkedList();
        s.add(new User("Elon","Musk"));
        s.add(new User("Tim","Cook"));
        s.add(new User("Sundar","Pichai"));
        s.add(new User("Satya","Nadella"));

        HashSet<User>set = new HashSet<>(s);

        for(var user:set ){
            //System.out.println(user);
        }
        System.out.println(s.contains(new User("Elon","Musk")));
        
    }
}
