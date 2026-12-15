// Stack is internally same as LinkedList

import java.util.*;
public class StackMethods {
    public static void main(String[] args) {
        
        Stack sc = new Stack<>();

        sc.push(10);
        sc.push(20);
        sc.push(30);
        sc.push(40);
        sc.push(50);
        sc.add(60);

        System.out.println(sc);

        // peek()
        // pop()
        System.out.println(sc.peek());  // jo top ahe to 
        System.out.println(sc.pop());   // jo top ahe tyla delete karun return karto
        System.out.println(sc);

        // boolean empty()
        System.out.println(sc.empty());
        // list jar empty -> returns true
        // list jar not empty -> returns false

        // int search(Object e)
        System.out.println(sc.search(20));
        // 20 cha index return karto
    }
}
