import java.util.TreeSet;
class SortingClass implements Comparable<SortingClass>{

    String str = null;
    SortingClass(String str){
        this.str = str;
    }

    public int compareTo(SortingClass str1){

        return this.str.compareTo(str1.str);
    }

    public String toString() {

        return str;
    }
}
public class TreeSetDemo6 {
    public static void main(String[] args) {
        
        TreeSet t = new TreeSet();

        t.add(new SortingClass("Adinath"));
        t.add(new SortingClass("Aishwarya"));
        t.add(new SortingClass("Amit"));
        t.add(new SortingClass("Om"));
        t.add(new SortingClass("Khose"));

        System.out.println(t);

    }
}

// 🧍‍♂️ 1. Student Ranking System 🏫
//  Flight Schedule Sorting 🕓