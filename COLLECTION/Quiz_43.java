import java.util.*;
class User {
    private String name;
    private int rollno;

    public User (String name,int rollno){
        this.name = name;
        this.rollno = rollno;
    }
    public String toString() {
        return name + "" + rollno;
    }
}
public class Quiz_43 {
    public static void main(String[] args) {
        
        SortedSet<User> set =  new TreeSet();

        set.add("Z",1);
        set.add("G",2);
        set.add("L",3);
        set.add("A",4);

        TreeSet<User> ts =new TreeSet();

        System.out.println(ts);

    }
}
