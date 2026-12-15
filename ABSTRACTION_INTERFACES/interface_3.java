// since java 1.8
// we can give body to the methods inside interface using 
// 1. default keyword   can be override 
// 2. static keyword    cannot override

import CONSTRUCTOR.demo;

interface Demo{
    default void Game() {
        System.out.println("Free-Fire");
    }
    static void Sport() {
        System.out.println("Football");
    }
    void Fun();
}
class DemoChild implements Demo {
    public void Fun() {

    }
    public void Game() {
        System.out.println("PUBG ");
    }
    public void Sport() {
        System.out.println("Cricket");
    }
}
public class interface_3 {
    public static void main(String[] args) {
        
        Demo obj = new DemoChild();             // we can give refernce of interface
        obj.Fun();
        obj.Game();
        obj.Sport();
        Demo.Sport();       // we can call it on interface name
        
    }
}
