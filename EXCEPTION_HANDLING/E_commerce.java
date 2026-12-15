/*Develop a Java program for an E-commerce order processing where some
products are initialized through multiple constructors, users can input some
product details manually, the system computes total order cost
dynamically, applies discount policies based on conditions, and presents a
detailed invoice summarizing the purchase.*/

import java.util.*;

class Order {

    int id;
    String name;
    double price;

    Order() {

        id = 0;
        String name= null;
        price = 0;

    }

    Order(String name,int id,double price,int count) {
        
        this.name = name;
        this.id = id;
        this.price = price;
        
    }

    double total_amount(int count) {
        return price * count;
    }

    void display(int count) {
        System.out.println(id + " "+name +" "+count +" "+price);
    }
}

public class E_commerce {
    
    public static void main(String args[]) {

        Scanner sc =new Scanner(System.in);

        System.out.println("Enter Product name :");
        String name = sc.nextLine();

        System.out.println("Enter Product Id ");
        int id = sc.nextInt();

        System.out.println("Enter price of product :");
        double price = sc.nextInt();

        System.out.println("Enter counts ");
        int count = sc.nextInt();

        Order obj = new Order(name , id ,price ,count );

        double total = obj.total_amount(count);

        double discount = 0;
        if(total >= 1000 && total <= 2000) {
            discount = (total *0.1);

        }else if(total >= 2000) {
            discount = (total * 0.3);
        }

        double Final_amount = total - discount;
        System.out.println("ID/n  name/n  count/n  price");

        obj.display(count);

        System.out.println("Total amount " + total);
        System.out.println("Discount "+discount);
        System.out.println("Final amount "+ Final_amount);

    }
}
