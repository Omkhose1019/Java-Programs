class X {
    {
        System.out.println(1);
    }
    static {
        System.out.println(2);
        // Before main starts, class X is loaded because we need new X() in line (1).
        // So static block of X runs:
    }
    public X() {
        new Y();
    }
    static class Y {
        {
            System.out.println(3);
        }
        static {
            System.out.println(4);
            // At this point, class Y is being loaded for the first time
            //  → static block of Y runs → prints 4. ekda class Load zala ki static block run hoto puna nahi
        }
    }
}
public class Quiz9 {
    public static void main(String[] args) {
        X x = new X();
        X.Y y = new X.Y();
    }
}
 // 2
 // 1
 // 4
 // 3
 // 3


//  ChatGPT said:
//  Yes 👍 that’s a great way to understand why System.out.println(1); works without error.
//  In Java, System.out is a PrintStream object, and PrintStream defines overloaded println() methods for almost every type.

//  Here are the main ones:
//  void println()                          // just prints a newline
//  void println(boolean x)
//  void println(char x)
//  void println(int x)
//  void println(long x)
//  void println(float x)
//  void println(double x)
//  void println(char[] x)
//  void println(String x)
//  void println(Object x)

//  Explanation
//  If you pass 1 → println(int x) is used.
//  If you pass "hello" → println(String x) is used.
//  If you pass 3.14 → println(double x) is used.
//  If you pass an object → println(Object x) is used (internally calls toString() on the object).
//  If you call with no arguments → just moves to the next line.
//  ✅ That’s why System.out.println(1); works perfectly fine — it matches the println(int x) method.