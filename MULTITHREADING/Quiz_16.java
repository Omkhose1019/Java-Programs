// important code revise 

class ThreadDemo extends Thread{
    ThreadDemo(ThreadGroup tg,String str) {
        super(tg,str);
    }
    public void run() {

    }
}
public class Quiz_16 {
    public static void main(String[] a){

        ThreadGroup tg = new ThreadGroup("C2W");
        //System.out.println(Thread.currentThread().getName());

        ThreadDemo t1 = new ThreadDemo(tg,"Java");
        t1.start();
        ThreadDemo t2 = new ThreadDemo(tg,"CPP");
        t2.start();
        ThreadDemo t3 = new ThreadDemo(tg, "PYTHON");
        t3.start();
        // System.out.println(Thread.currentThread().getThreadGroup().activeGroupCount());
        // System.out.println(Thread.currentThread().getName());

        Thread.currentThread().getThreadGroup().destroy();
        
    }
}

// if i compile on compile after 17 
    
//   warning: [removal] destroy() in ThreadGroup has been deprecated and marked for removal
    //          Thread.currentThread().getThreadGroup().destroy();
    //                                                 ^
    //  1 warning

// if i compile on version 8
//  Exception in thread "main" java.lang.IllegalThreadStateException
//          at java.base/java.lang.ThreadGroup.destroy(ThreadGroup.java:803)
//          at xyz.main(vv.java:26)


// JDK 8 → method fully supported, so JVM executes it → runtime exception when misused.
// JDK 17+ → method is being phased out. Compiler gives warning instead of treating it as a normal method call. 
// Runtime may still throw the exception, but developers are strongly discouraged from using it.

