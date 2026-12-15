// Real-Time Example of sorting by using comparable interface

import java.util.TreeSet;
class FootballClubs implements Comparable<FootballClubs>{
    String name = null;
    int Year;
    Float value;

    FootballClubs(String name,int Year,Float value){
        this.name = name;
        this.Year = Year;
        this.value = value;
    }

    public int compareTo(FootballClubs ft){

         return this.Year - ft.Year;          // if you want to sort by Establishing Year
        // return -this.name.compareTo(ft.name); // if you want to sort by Name of club
        // return (int)(this.value - ft.value); // if you want to sort by value of club

        // it gives ascending order by deafaul if you want descending use - (just before)
    }

    public String toString() {

        return name;
    }

}
public class TreeSetComparable {
    public static void main(String[] args) {
        
        TreeSet<FootballClubs> ts = new TreeSet<>();

        ts.add(new FootballClubs("FC Barcelona",1899,98.57f));
        ts.add(new FootballClubs("FC Bayern Munich",1908,88.57f));
        ts.add(new FootballClubs("Manchester City",1889,48.57f));
        ts.add(new FootballClubs("Real Madrid",1910,78.57f));
        ts.add(new FootballClubs("Manchester United",1899,78.57f));

        System.out.println(ts);
    }
}
