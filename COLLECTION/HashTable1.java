import java.util.*;

class Company  {

    String name;
    int empCount;

    Company(String name, int empCount) {

        this.name = name;
        this.empCount = empCount;
    }

    public int hashCode() {

        return this.empCount;
        
    }

    public String toString() {

        return name + ", " + empCount + " ";
    }

}

public class HashTable1 {
    public static void main(String[] args) {

        //Hashtable ht = new Hashtable<>();   // by default bukets in hashtable are 11
        Hashtable ht = new Hashtable<>(6);    //  now buckets are 6 here 
        Company cn1 = new Company("Amazon", 11);
        Company cn2 = new Company("Google", 12);
        Company cn3 = new Company("MicroSoft", 13);
        Company cn4 = new Company("Apple", 14);

        ht.put(cn1, "");
        ht.put(cn2, "");
        ht.put(cn3, "");
        ht.put(cn4, "");

        System.out.println(ht);
    }
}
