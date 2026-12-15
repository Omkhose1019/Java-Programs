import java.util.*;
import java.util.concurrent.*;

class SortingDemo implements Comparable<SortingDemo>, Runnable {

    String name;
    int rank;

    SortingDemo(String name, int rank) {

        this.name = name;
        this.rank = rank;

    }

    public int compareTo(SortingDemo r) {
        // Automatically call to compareTo no need to call explicitly
        return this.rank - r.rank;
    }

    public void run() {
        System.out.println("Name Of Student :" + name + " -> Rank :" + rank);
    }

    public String toString() {

        return name;
    }
}

class Patterns implements Runnable {

    /*
     * Patterns(ArrayList list){
     * for(int i = 0 ; i<2;i++) {
     * for(int j = 0;j<3; j++) {
     * System.out.print(list);
     * }
     * }
     * }
     */

     public void run() {
        
     }
    public void run(ArrayList list) {
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(list);
            }
        }
    }
}

public class Real_Time_Ex2 {
    public static void main(String[] args) {

        ArrayList arr = new ArrayList<>();

        arr.add('D');
        arr.add('B');
        arr.add('A');
        arr.add('F');
        arr.add('E');
        arr.add('C');

        Set<SortingDemo> set = new TreeSet<>();
        set.add(new SortingDemo("OM KHOSE", 5));
        set.add(new SortingDemo("AMIT", 3));
        set.add(new SortingDemo("ADITYA", 4));
        set.add(new SortingDemo("ADINATH", 2));
        set.add(new SortingDemo("AISHWARYA", 1));

        ExecutorService service = Executors.newFixedThreadPool(2);

        for (SortingDemo sortset : set) {
            service.execute(sortset);
        }

        for (Runnable ch : arr) {
            service.execute(ch);
        }
        service.shutdown();
    }
}