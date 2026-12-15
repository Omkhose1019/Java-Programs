import java.util.*;
class Movie{
    
    String name;
    double imdb;
    int year;

    Movie(String name,double imdb,int year){
        this.name = name;
        this.imdb = imdb;
        this.year = year;
    }

}

class SortbyYear implements Comparator<Movie> {
    public int compare(Movie obj1,Movie obj2) {

        return obj1.year - obj2.year;
    }
}
public class TreeMapDemo2 {
    public static void main(String[] args) {
        
        TreeMap<Movie,Integer> map = new TreeMap<Movie,Integer>(new SortbyYear());

        Movie m1 = new Movie("12th ", 9.1, 2023);
        Movie m2 = new Movie("Uri ", 8.8, 2019);
        Movie m3 = new Movie("SpiderMan ", 9.9, 2003);
        Movie m4 = new Movie("Bahubali ", 9.5, 2018);

        map.put(m1, 200);
        map.put(m2, 150);
        map.put(m3, 400);
        map.put(m4, 600);

        System.out.println(map);
    }
}
