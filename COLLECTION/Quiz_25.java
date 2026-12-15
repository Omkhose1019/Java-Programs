import java.util.ArrayList;
class User {
    private String name;
    
    public User(String name){
        this.name = name;
    }
    public String toString() {

        return name;
    }
}
public class Quiz_25 extends ArrayList<String> {
    public static void main(String[] args) {
        
        ArrayList<User>list = new ArrayList<>();

        list.add(new User("India"));
        list.add(new User("China"));
        list.add(new User("Bhutan"));
        list.add(new User("Indonesia"));

        String str = new String("India");
        System.out.println(str.equals(list.get(0).toString()));

    }
}
