
// error in this Code you can not write static int and static main() inside non-static inner class
class Outer {

    private static String Outerstr = "KHOSE";
    int x = 10;

    void OuterFun() {
        System.out.println("In OuterFun");
    }

    void OuterMeth() {
        System.out.println("In OuterMeth");

        class Inner {
            static int x = 20;

            void fun() {
                System.out.println("in fun inner");
            }

            public static void main(String[] args) {

                System.out.println(Outerstr);
                System.out.println(x);

                Outer obj = new Outer();
                obj.OuterFun();
                System.out.println(obj.x);

            }

        }
    }
}

// compile : javac method_local3.java
// run : java Outer\$1Inner
