// HashMap Dont care about comaparable interface

import java.util.*;
class StudentsRank implements Comparable<StudentsRank>{

    int rank;
    String name;
    double pointer;

    StudentsRank(int rank,String name,double pointer){
        this.rank = rank;
        this.name = name;
        this.pointer = pointer;
    }

    public int compareTo(StudentsRank o) {

        return this.rank - o.rank ;
    };

    public String toString(){

        //return name + " " + rank +" " + pointer + "";
        return rank+"";
    }
    
}
public class HAshMap2 {
    public static void main(String[] args){
        HashMap map = new HashMap();
        
        StudentsRank sr1 = new StudentsRank(1,"Amit", 9.9);
        StudentsRank sr2 = new StudentsRank(3,"OM", 6.9);
        StudentsRank sr3 = new StudentsRank(2,"Aditya", 8.9);
        StudentsRank sr4 = new StudentsRank(4,"Suraj", 5.9);
        
        map.put(sr1,"First");
        map.put(sr2,"Third");
        map.put(sr3,"Second");
        map.put(sr4,"Fourth");

        System.out.println(map);
    } 
}
