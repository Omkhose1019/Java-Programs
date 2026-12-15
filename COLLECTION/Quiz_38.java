import java.util.*;
class User {
    private String str;
    public User(String str) {
        this.str = str;
    }
    public String toString() {

        return str;
    }
}
public class Quiz_38 {
    public static void main(String[] args) {
       
        ArrayList<User> l = new ArrayList<>();

        l.add(new User("India"));
        l.add(new User("China"));
        l.add(new User("Bhutan"));
        l.add(new User("Indonesia"));

        HashSet<User> hs = new HashSet<>(l);

        System.out.println(hs.contains("Bhutan"));
        for(var User : hs)
        System.out.println(User);

    }
}
