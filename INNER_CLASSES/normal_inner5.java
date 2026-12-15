class Outer {
    
    int x = 10;
    static int y = 20;

    void fun() {
        System.out.println("In fun-Outer");
    }
    static void run() {
        System.out.println("In run-Outer");
    }
    class Inner {
        public static void main(String[] args) {
            System.out.println(Outer.y);
            Outer.run();
        }
    }
}
// compile:  javac normal_inner5.java
// run :     java Outer\$Inner
